package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.mapper.CompanyMapper;
import com.chaohu.campusparttime.service.CompanyAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class CompanyAuditServiceImpl implements CompanyAuditService {

    @Autowired
    private CompanyMapper companyMapper;

    @Override
    public Map<String, Object> getCompanyAudits(String qiyemingcheng, String sfsh,
                                                String startDate, String endDate,
                                                String sortField, String sortOrder,
                                                PageRequest pageRequest) {

        Map<String, Object> params = new HashMap<>();
        params.put("qiyemingcheng", qiyemingcheng);
        params.put("sfsh", sfsh);
        params.put("startDate", startDate);
        params.put("endDate", endDate);
        params.put("sortField", sortField);
        params.put("sortOrder", sortOrder);
        params.put("offset", (pageRequest.getPage() - 1) * pageRequest.getSize());
        params.put("limit", pageRequest.getSize());

        List<Company> list = companyMapper.selectCompanyAudits(params);
        Long total = companyMapper.countCompanyAudits(params);

        // 获取统计信息
        Map<String, Object> stats = getAuditStats();

        Map<String, Object> result = new HashMap<>();
        result.put("list", list);
        result.put("total", total);
        result.put("stats", stats);

        return result;
    }

    @Override
    @Transactional
    public void submitCompanyAudit(Company company) {
        companyMapper.updateAuditStatus(company);
    }

    @Override
    public Map<String, Object> getAuditStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("pendingCount", companyMapper.countByAuditStatus("待审核"));
        stats.put("approvedCount", companyMapper.countByAuditStatus("是"));
        stats.put("rejectedCount", companyMapper.countByAuditStatus("否"));
        stats.put("totalCount", companyMapper.countByAuditStatus(null));
        return stats;
    }
}