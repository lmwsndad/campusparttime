package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.service.ApplicationService;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.JobApplication;
import com.chaohu.campusparttime.mapper.ApplicationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationMapper applicationMapper;


    @Override
    public ApiResponse<Map<String, Object>> getApplicationStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            // 使用正确的字段名查询
            Long totalApplications = applicationMapper.countTotalApplications();
            Long todayApplications = applicationMapper.countTodayApplications();
            List<Map<String, Object>> statusDistribution = applicationMapper.countApplicationsByStatus();
            List<Map<String, Object>> sfshDistribution = applicationMapper.countApplicationsBySfsh();
            List<Map<String, Object>> categoryDistribution = applicationMapper.countApplicationsByCategory();

            stats.put("totalApplications", totalApplications != null ? totalApplications : 0);
            stats.put("todayApplications", todayApplications != null ? todayApplications : 0);
            stats.put("statusDistribution", statusDistribution);
            stats.put("sfshDistribution", sfshDistribution);
            stats.put("categoryDistribution", categoryDistribution);

            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取申请统计失败", e);
            return ApiResponse.error(500, "获取申请统计失败");
        }
    }

    @Override
    public List<JobApplication> getJobApplications(Map<String, Object> params) {
        return applicationMapper.selectJobApplications(params);
    }

    @Override
    public Long getJobApplicationCount(Map<String, Object> params) {
        return applicationMapper.selectJobApplicationCount(params);
    }

    @Override
    public void auditApplication(JobApplication jobApplication) {
        log.info("开始审核申请: {}", jobApplication);

        applicationMapper.updateAuditStatus(jobApplication);
    }

    @Override
    public List<JobApplication> getApprovedApplications(String qiyezhanghao) {
        return applicationMapper.selectApprovedApplications(qiyezhanghao);
    }

}