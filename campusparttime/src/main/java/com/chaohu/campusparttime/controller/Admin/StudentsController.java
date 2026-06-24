package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Student;
import com.chaohu.campusparttime.service.ResetPasswordService;
import com.chaohu.campusparttime.service.StudentService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Slf4j
public class StudentsController {
    @Autowired
    private StudentService studentService;
    @Autowired
    private ResetPasswordService resetPasswordService;

    @GetMapping("/students")
    public ApiResponse<List<Student>> getStudents(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String xueli,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        // 如果有搜索参数，使用搜索功能
        if (keyword != null || xueli != null || startDate != null || endDate != null) {
            return studentService.searchStudents(keyword, xueli, startDate, endDate);
        }

        // 否则返回所有学生
        return studentService.getAllStudents();
    }

    /**
     * 获取单个学生信息
     */
    @GetMapping("/student/{id}")
    public ApiResponse<Student> getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    /**
     * 更新学生信息
     */
    @PutMapping("/student/{id}")
    public ApiResponse<?> updateStudent(@PathVariable Long id, @RequestBody Map<String, Object> updates) {
        return studentService.updateStudent(id, updates);
    }

    /**
     * 删除学生
     */
    @DeleteMapping("/student/{id}")
    public ApiResponse<?> deleteStudent(@PathVariable Long id) {
        return studentService.deleteStudent(id);
    }



    // 批量删除学生
    @PostMapping("/students/batch-delete")
    public ApiResponse<?> deleteStudentsBatch(@RequestBody Map<String, List<Long>> request) {
        try {
            log.info("接收到批量删除学生请求");

            List<Long> studentIds = request.get("ids");
            if (studentIds == null || studentIds.isEmpty()) {
                return ApiResponse.error(400, "请选择要删除的学生");
            }

            log.info("要删除的学生ID列表: {}", studentIds);
            return studentService.deleteStudentsBatch(studentIds);
        } catch (Exception e) {
            log.error("批量删除学生失败", e);
            return ApiResponse.error(500, "批量删除失败: " + e.getMessage());
        }
    }

    /**
     * 获取学生统计信息
     */
    @GetMapping("/student/stats")
    public ApiResponse<Map<String, Object>> getStudentStats() {
        return studentService.getStudentStats();
    }

    /**
     * 重置指定用户的密码
     * @param studentId 用户ID
     * @return 重置结果
     */
    @PostMapping("/student/{studentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'COMPANY_ADMIN')")
    public ApiResponse<Void> resetUserPassword(@PathVariable Long studentId) {
        try {
            log.info("重置指定用户密码，目标用户ID: {}, 操作者ID: {}",
                    studentId, UserContext.getCurrentUserId());

            boolean success = resetPasswordService.resetStudentPassword(studentId);

            if (success) {
                return ApiResponse.success("用户密码重置成功，新密码为：123456", null);
            } else {
                return ApiResponse.error("密码重置失败，用户不存在");
            }
        } catch (Exception e) {
            log.error("重置用户密码异常，用户ID: {}", studentId, e);
            return ApiResponse.error("密码重置失败：" + e.getMessage());
        }
    }
}
