package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.service.ResetPasswordService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@Slf4j
public class AdminCompanyController {
    @Autowired
    private CompanyService companyService;
    @Autowired
    private ResetPasswordService resetPasswordService;
    // 获取企业列表（支持搜索和分页）
    @GetMapping("/companies")
    public ApiResponse<?> getCompanies(
            @RequestParam(required = false) String qiyezhanghao,
            @RequestParam(required = false) String qiyemingcheng,
            @RequestParam(required = false) String sfsh,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        try {
            // 调用 CompanyService 的查询方法
            Map<String, Object> result = companyService.getCompanies(qiyezhanghao, qiyemingcheng, sfsh, pageNum, pageSize);
            return ApiResponse.success(result);
        } catch (Exception e) {
            return ApiResponse.error(500, "获取企业列表失败");
        }
    }



    // 企业审核接口
    @PostMapping("/company/{companyId}/audit")
    public ApiResponse<?> auditCompany(@PathVariable Long companyId,
                                       @RequestParam String status,
                                       @RequestParam(required = false) String feedback) {
        try {
            log.info("接收到企业审核请求, companyId: {}, status: {}, feedback: {}", companyId, status, feedback);

            boolean result = companyService.auditCompany(companyId, status, feedback);
            if (result) {
                log.info("企业审核成功, companyId: {}", companyId);
                return ApiResponse.success("审核操作成功");
            } else {
                log.error("企业审核失败, companyId: {}", companyId);
                return ApiResponse.error(500, "审核操作失败，企业不存在或更新失败");
            }
        } catch (Exception e) {
            log.error("企业审核异常, companyId: {}", companyId, e);
            return ApiResponse.error(500, "审核操作失败: " + e.getMessage());
        }
    }

    // 删除企业接口
    @DeleteMapping("/company/{id}")
    public ApiResponse<?> deleteCompany(@PathVariable Long id) {
        try {
            log.info("接收到删除企业请求, id: {}", id);

            boolean result = companyService.deleteCompany(id);
            if (result) {
                log.info("企业删除成功, id: {}", id);
                return ApiResponse.success("删除成功");
            } else {
                log.error("企业删除失败, id: {}", id);
                return ApiResponse.error(500, "删除失败，企业不存在或删除失败");
            }
        } catch (Exception e) {
            log.error("删除企业异常, id: {}", id, e);
            return ApiResponse.error(500, "删除失败: " + e.getMessage());
        }
    }

    /**
     * 重置指定用户的密码
     * @param companyId 用户ID
     * @return 重置结果
     */
    @PostMapping("/company/{companyId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'COMPANY_ADMIN')")
    public ApiResponse<Void> resetUserPassword(@PathVariable Long companyId) {
        try {
            log.info("重置指定用户密码，目标用户ID: {}, 操作者ID: {}",
                    companyId, UserContext.getCurrentUserId());

            boolean success = resetPasswordService.resetConpanyPassword(companyId);

            if (success) {
                return ApiResponse.success("用户密码重置成功，新密码为：123456", null);
            } else {
                return ApiResponse.error("密码重置失败，用户不存在");
            }
        } catch (Exception e) {
            log.error("重置用户密码异常，用户ID: {}", companyId, e);
            return ApiResponse.error("密码重置失败：" + e.getMessage());
        }
    }
}
