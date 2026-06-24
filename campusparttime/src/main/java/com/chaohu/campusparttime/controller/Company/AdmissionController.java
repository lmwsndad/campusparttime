package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Admission;
import com.chaohu.campusparttime.service.AdmissionService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 录取信息控制器
 */
@RestController
@RequestMapping("/api/admission")
@RequiredArgsConstructor
@Slf4j
public class AdmissionController {

    private final AdmissionService admissionService;

    /**
     * 获取可录取学生列表
     */
    @GetMapping("/available-students")
    public ApiResponse<List<Map<String, Object>>> getAvailableStudents() {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        log.info("获取可录取学生，企业ID: {}, 角色: {}", companyId, userRole);

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        List<Map<String, Object>> students = admissionService.getAvailableStudents(companyId);
        log.info("返回 {} 个可录取学生", students.size());

        return ApiResponse.success(students);
    }

    /**
     * 获取录取列表
     */
    @GetMapping("/list")
    public ApiResponse<PageResult<Admission>> getAdmissionList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String studentName,
            @RequestParam(required = false) String positionName,
            @RequestParam(required = false) String admissionDate) {

        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        log.info("查询录取列表，企业ID: {}, 角色: {}", companyId, userRole);

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        PageResult<Admission> result = admissionService.getAdmissionList(
                companyId, pageNum, pageSize, studentName, positionName, admissionDate);

        return ApiResponse.success(result);
    }

    /**
     * 获取企业发布的岗位列表
     */
    @GetMapping("/positions")
    public ApiResponse<List<Map<String, Object>>> getPositionList() {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        List<Map<String, Object>> positions = admissionService.getPositionList(companyId);
        return ApiResponse.success(positions);
    }

    /**
     * 新增录取信息
     */
    @PostMapping
    public ApiResponse<Void> createAdmission(@RequestBody Admission admission) {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        // 设置企业ID（Long类型），后面会转换为账号
        admission.setQiyezhanghao(companyId.toString());

        admissionService.createAdmission(admission);
        return ApiResponse.success("录取成功",null);
    }

    /**
     * 更新录取信息
     */
    @PutMapping
    public ApiResponse<Void> updateAdmission(@RequestBody Admission admission) {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        // 验证权限：只能修改自己企业的录取信息
        admissionService.validateCompanyPermission(admission.getId(), companyId);
        admissionService.updateAdmission(admission);
        return ApiResponse.success("更新成功",null);
    }

    /**
     * 标记为离职
     */
    @PutMapping("/{id}/terminate")
    public ApiResponse<Void> terminateAdmission(@PathVariable Long id) {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        // 验证权限
        admissionService.validateCompanyPermission(id, companyId);
        admissionService.terminateAdmission(id);
        return ApiResponse.success("标记为离职成功",null);
    }

    /**
     * 获取录取详情
     */
    @GetMapping("/{id}")
    public ApiResponse<Admission> getAdmissionDetail(@PathVariable Long id) {
        Long companyId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        // 验证权限
        admissionService.validateCompanyPermission(id, companyId);
        Admission admission = admissionService.getAdmissionDetail(id);
        return ApiResponse.success(admission);
    }
}