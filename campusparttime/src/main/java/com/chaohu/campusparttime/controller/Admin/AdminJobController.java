package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.entity.Job;
import com.chaohu.campusparttime.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员兼职管理控制器
 */
@RestController
@RequestMapping("/api/admin/jobs")
public class AdminJobController {

    @Autowired
    private JobService jobService;

    /**
     * 分页查询兼职职位
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getJobs(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String[] publishDate) {

        Map<String, Object> result = new HashMap<>();
        try {
            String startDate = null;
            String endDate = null;

            if (publishDate != null && publishDate.length == 2) {
                startDate = publishDate[0];
                endDate = publishDate[1];
            }

            List<Job> jobs = jobService.getJobsByCondition(keyword, status, category, startDate, endDate);

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", jobs);
            data.put("total", jobs.size());
            result.put("data", data);

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "加载职位列表失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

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

    /**
     * 删除职位
     */
    @DeleteMapping("/{jobId}")
    public ResponseEntity<Map<String, Object>> deleteJob(@PathVariable Long jobId) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobService.deleteJob(jobId);
            if (success) {
                result.put("code", 200);
                result.put("message", "删除成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "删除失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }
}