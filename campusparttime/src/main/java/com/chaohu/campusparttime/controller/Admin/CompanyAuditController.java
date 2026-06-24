package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.service.CompanyAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/company-audit")
public class CompanyAuditController {

    @Autowired
    private CompanyAuditService companyAuditService;

    /**
     * 获取企业审核列表
     */
    @GetMapping("/list")
    public ApiResponse<Map<String, Object>> getCompanyAudits(
            @RequestParam(required = false) String qiyemingcheng,
            @RequestParam(required = false) String sfsh,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String sortField,
            @RequestParam(required = false) String sortOrder) {

        PageRequest pageRequest = new PageRequest(page, size);
        Map<String, Object> result = companyAuditService.getCompanyAudits(
                qiyemingcheng, sfsh, startDate, endDate, sortField, sortOrder, pageRequest);
        return ApiResponse.success(result);
    }

    /**
     * 提交企业审核
     */
    @PostMapping("/submit")
    public ApiResponse<Void> submitCompanyAudit(@RequestBody Company company) {
        companyAuditService.submitCompanyAudit(company);
        return ApiResponse.success("审核提交成功",null);
    }

    /**
     * 获取审核统计
     */
    @GetMapping("/stats")
    public ApiResponse<Map<String, Object>> getAuditStats() {
        Map<String, Object> stats = companyAuditService.getAuditStats();
        return ApiResponse.success(stats);
    }
}