package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.mapper.JobMapper;
import com.chaohu.campusparttime.service.JobAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class JobAuditServiceImpl implements JobAuditService {

    @Autowired
    private JobMapper jobMapper;

    @Override
    public Map<String, Object> getJobAudits(String keyword, String auditStatus, String category,
                                            String startDate, String endDate, PageRequest pageRequest) {

        // 转换前端状态到数据库状态
        String status = convertAuditStatusToDb(auditStatus);

        Map<String, Object> params = new HashMap<>();
        params.put("keyword", keyword);
        params.put("status", status);
        params.put("jianzhifenlei", category);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("offset", (pageRequest.getPage() - 1) * pageRequest.getSize());
        params.put("limit", pageRequest.getSize());

        // 获取职位列表
        List<Map<String, Object>> list = jobMapper.selectJobAudits(params);

        // 获取总数
        Long total = jobMapper.countJobAudits(params);

        // 转换数据库状态到前端状态
        list.forEach(this::convertDbStatusToFrontend);

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total);
        result.put("stats", getAuditStats());

        return result;
    }

    @Override
    @Transactional
    public void submitJobAudit(Long jobId, Map<String, Object> auditForm) {
        String result = (String) auditForm.get("result");
        String remark = (String) auditForm.get("remark");

        // 转换审核结果到数据库状态：active 和 closed
        String status = convertAuditStatusToDb(result);

        Map<String, Object> params = new HashMap<>();
        params.put("id", jobId);
        params.put("status", status);

        jobMapper.updateJobAuditStatus(params);
    }

    @Override
    @Transactional
    public void batchAuditJobs(List<Long> jobIds, Map<String, Object> auditData) {
        String status = (String) auditData.get("status");
        // 转换审核结果到数据库状态
        String dbStatus = convertAuditStatusToDb(status);

        for (Long jobId : jobIds) {
            Map<String, Object> params = new HashMap<>();
            params.put("id", jobId);
            params.put("status", dbStatus);
            jobMapper.updateJobAuditStatus(params);
        }
    }

    private Map<String, Object> getAuditStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("pendingCount", jobMapper.countByStatus("pending"));
        stats.put("approvedCount", jobMapper.countByStatus("active"));
        stats.put("rejectedCount", jobMapper.countByStatus("closed"));
        return stats;
    }

    private String convertAuditStatusToDb(String auditStatus) {
        if (auditStatus == null) return null;
        switch (auditStatus) {
            case "pending": return "pending";
            case "approved": return "active";
            case "rejected": return "closed";
            default: return auditStatus;
        }
    }

    private void convertDbStatusToFrontend(Map<String, Object> job) {
        String dbStatus = (String) job.get("status");
        if (dbStatus != null) {
            switch (dbStatus) {
                case "pending":
                    job.put("auditStatus", "pending");
                    break;
                case "active":
                    job.put("auditStatus", "approved");
                    break;
                case "closed":
                    job.put("auditStatus", "rejected");
                    break;
                default:
                    job.put("auditStatus", dbStatus);
            }
        }
    }
}