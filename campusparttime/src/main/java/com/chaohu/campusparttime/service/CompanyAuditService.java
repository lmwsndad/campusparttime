package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.Company;
import org.springframework.stereotype.Service;

import java.util.Map;
@Service
public interface CompanyAuditService {

    /**
     * 获取企业审核列表
     */
    Map<String, Object> getCompanyAudits(String qiyemingcheng, String sfsh,
                                         String startDate, String endDate,
                                         String sortField, String sortOrder,
                                         PageRequest pageRequest);

    /**
     * 提交企业审核
     */
    void submitCompanyAudit(Company company);

    /**
     * 获取审核统计
     */
    Map<String, Object> getAuditStats();
}