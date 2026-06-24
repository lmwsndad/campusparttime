package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/student/profile")
@RequiredArgsConstructor
public class StudentProfileController {

    private final StudentProfileService studentProfileService;

    /**
     * 获取当前登录学生个人信息
     */
    @GetMapping("/info")
    public ApiResponse<Map<String, Object>> getStudentInfo(@RequestParam String studentId) {
        // 这里可以添加权限验证，确保studentId是当前登录用户
        return ApiResponse.success(studentProfileService.getStudentInfo(studentId));
    }

    /**
     * 更新学生个人信息
     */
    @PutMapping("/info")
    public ApiResponse<Boolean> updateStudentInfo(@RequestBody Map<String, Object> params) {
        String studentId = (String) params.get("studentId");
        Map<String, Object> updateData = (Map<String, Object>) params.get("updateData");

        // 验证权限：确保只能修改自己的信息
        // 这里可以添加权限验证逻辑

        return ApiResponse.success(studentProfileService.updateStudentInfo(studentId, updateData));
    }

    /**
     * 获取学生统计信息
     */
    @GetMapping("/stats")
    public ApiResponse<Map<String, Object>> getStudentStats(@RequestParam String studentId) {
        // 验证权限
        return ApiResponse.success(studentProfileService.getStudentStats(studentId));
    }

    /**
     * 获取简历列表
     */
    @GetMapping("/resumes")
    public ApiResponse<Object> getResumeList(@RequestParam String studentId) {
        // 验证权限
        return ApiResponse.success(studentProfileService.getResumeList(studentId));
    }

    /**
     * 获取申请记录
     */
    @GetMapping("/applications")
    public ApiResponse<Object> getApplicationRecords(@RequestParam String studentId) {
        // 验证权限
        return ApiResponse.success(studentProfileService.getApplicationRecords(studentId));
    }

    @PostMapping("/password")
    public ApiResponse<Boolean> changePassword(@RequestBody Map<String, String> params) {
        try {
            String studentId = params.get("studentId");
            String oldPassword = params.get("oldPassword");
            String newPassword = params.get("newPassword");

            if (studentId == null || oldPassword == null || newPassword == null) {
                return ApiResponse.error(400, "参数不完整");
            }

            boolean result = studentProfileService.changePassword(studentId, oldPassword, newPassword);
            if (result) {
                return ApiResponse.success("密码修改成功", true);
            } else {
                return ApiResponse.error("密码修改失败");
            }
        } catch (Exception e) {
            return ApiResponse.error("修改密码异常：" + e.getMessage());
        }
    }

    /**
     * 上传头像
     */
    @PostMapping("/avatar")
    public ApiResponse<String> uploadAvatar(@RequestParam String studentId,
                                            @RequestParam String avatarUrl) {
        // 验证权限
        return ApiResponse.success(studentProfileService.uploadAvatar(studentId, avatarUrl));
    }
}