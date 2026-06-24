package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Admin;
import com.chaohu.campusparttime.entity.MessageBoard;
import com.chaohu.campusparttime.entity.Student;
import com.chaohu.campusparttime.service.AdminService;
import com.chaohu.campusparttime.service.CompanyService;
import com.chaohu.campusparttime.service.StudentService;
import com.chaohu.campusparttime.util.UserContext;
import jakarta.servlet.http.HttpServletRequest;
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
public class AdminController {

    private final AdminService adminService;

    @GetMapping("/{id}")
    public ApiResponse<Admin> getAdminById(@PathVariable Long id) {
        try {
            Admin admin = adminService.getAdminById(id);
            if (admin != null) {
                return ApiResponse.success(admin);
            } else {
                return ApiResponse.error(404, "管理员不存在");
            }
        } catch (Exception e) {
            log.error("获取管理员信息失败: ", e);
            return ApiResponse.error(500, "服务器内部错误");
        }
    }

    @GetMapping("/list")
    public ApiResponse<List<Admin>> getAllAdmins() {
        List<Admin> admins = adminService.getAllAdmins();
        return ApiResponse.success(admins);
    }

    @PostMapping("/save")
    public ApiResponse<?> saveOrUpdateAdmin(@RequestBody Admin admin) {
        boolean result = adminService.saveOrUpdateAdmin(admin);
        return result ? ApiResponse.success("管理员保存成功") : ApiResponse.error(500, "管理员保存失败");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<?> deleteAdmin(@PathVariable Long id) {
        boolean result = adminService.deleteAdmin(id);
        return result ? ApiResponse.success("管理员删除成功") : ApiResponse.error(500, "管理员删除失败");
    }

    @PostMapping("/login")
    public ApiResponse<Admin> login(@RequestBody Map<String, String> loginRequest) {
        String username = loginRequest.get("username");
        String password = loginRequest.get("password");
        Admin admin = adminService.login(username, password);
        return admin != null ? ApiResponse.success("登录成功", admin) : ApiResponse.error(401, "用户名或密码错误");
    }

    @PostMapping("/logout")
    public ApiResponse<Boolean> logout(HttpServletRequest request) {
        try {
            // 获取token（根据您的认证方式调整）
            String token = request.getHeader("Authorization");
            if (token != null && token.startsWith("Bearer ")) {
                token = token.substring(7);
            }

            // 这里可以添加token黑名单、清除session等逻辑
            // 根据您的认证框架来具体实现

            System.out.println("用户退出登录，token: " + token);

            return ApiResponse.success("退出登录成功", true);
        } catch (Exception e) {
            return ApiResponse.error("退出登录失败: " + e.getMessage());
        }
    }

}