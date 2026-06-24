package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.service.JobAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/job-audit")
public class JobAuditController {

    @Autowired
    private JobAuditService jobAuditService;

    /**
     * 获取职位审核列表
     */
    @GetMapping("/list")
    public ApiResponse<Map<String, Object>> getJobAudits(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String auditStatus,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        PageRequest pageRequest = new PageRequest(page, size);
        Map<String, Object> result = jobAuditService.getJobAudits(
                keyword, auditStatus, category, startDate, endDate, pageRequest);
        return ApiResponse.success(result);
    }

    /**
     * 提交职位审核
     */
    @PostMapping("/{jobId}/audit")
    public ApiResponse<Void> submitJobAudit(@PathVariable Long jobId,
                                            @RequestBody Map<String, Object> auditForm) {
        jobAuditService.submitJobAudit(jobId, auditForm);
        return ApiResponse.success("审核提交成功", null);
    }

    /**
     * 批量审核职位
     */
    @PostMapping("/batch-audit")
    public ApiResponse<Void> batchAuditJobs(@RequestBody Map<String, Object> batchAuditRequest) {
        // 修复类型转换问题
        @SuppressWarnings("unchecked")
        List<Object> jobIdsObj = (List<Object>) batchAuditRequest.get("jobIds");
        @SuppressWarnings("unchecked")
        Map<String, Object> auditData = (Map<String, Object>) batchAuditRequest.get("auditData");

        // 将Integer转换为Long
        List<Long> jobIds = jobIdsObj.stream()
                .map(id -> {
                    if (id instanceof Integer) {
                        return ((Integer) id).longValue();
                    } else if (id instanceof Long) {
                        return (Long) id;
                    } else {
                        return Long.valueOf(id.toString());
                    }
                })
                .toList();

        jobAuditService.batchAuditJobs(jobIds, auditData);
        return ApiResponse.success("批量审核成功",null);
    }
}