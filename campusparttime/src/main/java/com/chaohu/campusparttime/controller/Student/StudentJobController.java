package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class StudentJobController {

    private final JobService jobService;

    /**
     * 获取兼职列表
     */
    @GetMapping
    public ApiResponse<?> getJobs(PageRequest pageRequest) {
        return jobService.getJobs(pageRequest);
    }

    /**
     * 获取兼职详情
     */
    @GetMapping("/{id}")
    public ApiResponse<?> getJobDetail(@PathVariable Long id) {
        return jobService.getJobDetail(id);
    }

    /**
     * 申请兼职
     */
    @PostMapping("/{id}/apply")
    public ApiResponse<?> applyJob(@PathVariable Long id, @RequestParam String studentId) {
        return jobService.applyJob(id, studentId);
    }

//    /**
//     * 检查申请状态
//     */
//    @GetMapping("/{id}/check-apply")
//    public ApiResponse<?> checkApplyStatus(@PathVariable Long id, @RequestParam String studentId) {
//        try {
//            // 先获取职位信息
//            ApiResponse<?> jobResponse = jobService.getJobDetail(id);
//            if (jobResponse.getCode() != 200) {
//                return jobResponse;
//            }
//
//            // 检查申请状态
//            boolean applied = jobService.checkStudentApplied(
//                    ((com.chaohu.campusparttime.entity.Job) jobResponse.getData()).getJianzhimingcheng(),
//                    studentId
//            );
//
//            return ApiResponse.success(applied);
//        } catch (Exception e) {
//            return ApiResponse.error("检查申请状态失败");
//        }
//    }

    /**
     * 审核职位
     */
    @PutMapping("/{jobId}/audit")
    public ResponseEntity<Map<String, Object>> auditJob(@PathVariable Long jobId, @RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String status = params.get("status");
            if (status == null) {
                result.put("code", 400);
                result.put("message", "审核状态不能为空");
                return ResponseEntity.badRequest().body(result);
            }

            // 前端状态到数据库状态的映射
            String dbStatus;
            if ("approved".equals(status)) {
                dbStatus = "active";
            } else if ("rejected".equals(status)) {
                dbStatus = "closed";
            } else if ("pending".equals(status)) {
                dbStatus = "pending";
            } else {
                dbStatus = status;
            }

            boolean success = jobService.updateJobStatus(jobId, dbStatus);
            if (success) {
                result.put("code", 200);
                result.put("message", "审核操作成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "审核操作失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "审核操作失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }
}