package com.chaohu.campusparttime.controller.Company;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Company;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.util.UserContext;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * 企业信息控制器
 */
@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;

    /**
     * 获取当前登录企业信息
     */
    @GetMapping("/profile")
    public ApiResponse<Company> getCompanyProfile() {
        // 从用户上下文中获取企业账号
        Long userId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        Company company = companyService.getCompanyById(userId);
        return ApiResponse.success(company);
    }

    /**
     * 更新企业信息
     */
    @PutMapping("/profile")
    public ApiResponse<Void> updateCompanyProfile(@RequestBody Company company) {
        // 验证当前用户权限
        Long userId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        // 设置当前用户ID，确保只能修改自己的信息
        company.setId(userId);
        companyService.updateCompany(company);
        return ApiResponse.success("企业信息更新成功",null);
    }

    /**
     * 修改密码
     */
    @PostMapping("/change-password")
    public ApiResponse<Void> changePassword(@RequestBody Map<String, String> passwordInfo) {
        Long userId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        String oldPassword = passwordInfo.get("oldPassword");
        String newPassword = passwordInfo.get("newPassword");

        companyService.changePassword(userId, oldPassword, newPassword);
        return ApiResponse.success("密码修改成功",null);
    }

    /**
     * 上传营业执照
     */
    @PostMapping("/upload-license")
    public ApiResponse<String> uploadLicense(@RequestBody Map<String, String> request) {
        Long userId = UserContext.getCurrentUserId();
        String userRole = UserContext.getCurrentUserRole();

        if (!"company".equals(userRole)) {
            throw new RuntimeException("当前用户不是企业用户");
        }

        String licenseUrl = request.get("licenseUrl");
        companyService.updateLicense(userId, licenseUrl);
        return ApiResponse.success("营业执照上传成功", licenseUrl);
    }
}