package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
@Service
public interface JobAuditService {

    /**
     * 获取职位审核列表
     */

    Map<String, Object> getJobAudits(String keyword, String auditStatus, String category,
                                     String startDate, String endDate, PageRequest pageRequest);

    /**
     * 提交职位审核
     */
    void submitJobAudit(Long jobId, Map<String, Object> auditForm);

    /**
     * 批量审核职位
     */
    void batchAuditJobs(List<Long> jobIds, Map<String, Object> auditData);
}