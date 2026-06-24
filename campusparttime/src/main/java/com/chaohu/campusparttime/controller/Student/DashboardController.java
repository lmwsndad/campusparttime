package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.ApplyJobDTO;
import com.chaohu.campusparttime.dto.DashboardStatsVO;
import com.chaohu.campusparttime.dto.JobVO;
import com.chaohu.campusparttime.service.DashboardService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 仪表板控制器
 * 处理学生仪表板相关请求
 */
@RestController
@RequestMapping("/api/dashboard")
@Slf4j
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    /**
     * 获取学生统计数据
     * @param studentId 学生ID（从请求头或参数获取）
     * @return 统计数据
     */
    @GetMapping("/student/stats")
    public ApiResponse<DashboardStatsVO> getStudentStats(@RequestHeader("X-User-Id") Long studentId) {
        try {
            log.info("获取学生统计数据，学生ID: {}", studentId);
            DashboardStatsVO stats = dashboardService.getStudentStats(studentId);
            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取学生统计数据失败", e);
            return ApiResponse.error("获取统计数据失败");
        }
    }

    /**
     * 获取推荐职位列表
     * @param studentId 学生ID
     * @return 推荐职位列表
     */
    @GetMapping("/student/recommend-jobs")
    public ApiResponse<List<JobVO>> getRecommendJobs(@RequestHeader("X-User-Id") Long studentId) {
        try {
            log.info("获取推荐职位，学生ID: {}", studentId);
            List<JobVO> jobs = dashboardService.getRecommendJobs(studentId);
            return ApiResponse.success(jobs);
        } catch (Exception e) {
            log.error("获取推荐职位失败", e);
            return ApiResponse.error("获取推荐职位失败");
        }
    }

    /**
     * 申请职位
     * @param applyJobDTO 申请请求DTO
     * @param studentId 学生ID
     * @return 申请结果
     */
    @PostMapping("/student/apply-job")
    public ApiResponse<String> applyJob(@RequestBody ApplyJobDTO applyJobDTO,
                                        @RequestHeader("X-User-Id") Long studentId) {
        try {
            log.info("学生申请职位，学生ID: {}, 职位ID: {}", studentId, applyJobDTO.getJobId());
            boolean success = dashboardService.applyJob(studentId, applyJobDTO.getJobId());
            if (success) {
                return ApiResponse.success("申请成功");
            } else {
                return ApiResponse.error("申请失败，请勿重复申请");
            }
        } catch (Exception e) {
            log.error("申请职位失败", e);
            return ApiResponse.error("申请职位失败");
        }
    }
}