package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Admin;
import com.chaohu.campusparttime.mapper.AdminProfileMapper;
import com.chaohu.campusparttime.service.AdminProfileService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;
@Slf4j
@RestController
@RequestMapping("/api/admin/profile")
@RequiredArgsConstructor
public class AdminProfileController {

    private final AdminProfileService adminProfileService;
    private final AdminProfileMapper adminProfileMapper;

    /**
     * 获取管理员信息
     *
     * @return
     */
    @GetMapping
    public ApiResponse<Map<String, Object>> getProfile() {
        try {
            // 假设当前管理员ID为1，实际项目中应该从JWT token中获取
            Long adminId = 1L;
            Map<String, Object> adminInfo = adminProfileService.getAdminInfo(adminId);
            return adminInfo != null ? ApiResponse.success(adminInfo) :
                    ApiResponse.error("获取管理员信息失败");
        } catch (Exception e) {
            return ApiResponse.error("获取管理员信息失败: " + e.getMessage());
        }
    }

    /**
     * 更新管理员信息
     *
     * @param admin
     * @return
     */
    @PutMapping
    public ApiResponse<Boolean> updateProfile(@RequestBody Admin admin) {
        try {
            // 设置当前管理员ID
            admin.setId(1L);
            boolean result = adminProfileService.updateProfile(admin);
            return result ? ApiResponse.success("个人信息更新成功", true) :
                    ApiResponse.error("更新失败");
        } catch (Exception e) {
            return ApiResponse.error("更新失败: " + e.getMessage());
        }
    }

    /**
     * 修改密码
     *
     * @param passwordData
     * @return
     */
    @PostMapping("/change-password")
    public ApiResponse<Boolean> changePassword(@RequestBody Map<String, String> passwordData) {
        try {
            String currentPassword = passwordData.get("currentPassword");
            String newPassword = passwordData.get("newPassword");
            Long adminId = 1L;

            // 添加详细的调试信息
            System.out.println("=== 密码修改调试信息 ===");
            System.out.println("接收到的当前密码: " + currentPassword);
            System.out.println("接收到的新密码: " + newPassword);
            System.out.println("当前密码长度: " + currentPassword.length());
            System.out.println("新密码长度: " + newPassword.length());

            boolean result = adminProfileService.changePassword(adminId, currentPassword, newPassword);
            return result ? ApiResponse.success("密码修改成功", true) :
                    ApiResponse.error("当前密码错误");
        } catch (Exception e) {
            System.out.println("修改密码异常: " + e.getMessage());
            e.printStackTrace();
            return ApiResponse.error("修改密码失败: " + e.getMessage());
        }
    }

    /**
     * 上传头像
     *
     * @param file
     * @return
     */
    @PostMapping("/upload-avatar")
    public ApiResponse<Map<String, String>> uploadAvatar(@RequestParam("avatar") MultipartFile file) {
        try {
            log.info("收到头像上传请求，文件名: {}, 大小: {} bytes",
                    file.getOriginalFilename(), file.getSize());

            Long adminId = 1L;

            if (file.isEmpty()) {
                log.warn("头像文件为空");
                return ApiResponse.error("请选择头像文件");
            }

            // 检查文件类型
            String contentType = file.getContentType();
            if (contentType == null || (!contentType.startsWith("image/jpeg") && !contentType.startsWith("image/png"))) {
                log.warn("不支持的文件类型: {}", contentType);
                return ApiResponse.error("只支持JPEG和PNG格式的图片");
            }

            // 检查文件大小（2MB以内）
            if (file.getSize() > 2 * 1024 * 1024) {
                log.warn("文件过大: {} bytes", file.getSize());
                return ApiResponse.error("头像大小不能超过2MB");
            }

            // 调用服务处理文件上传
            String avatarUrl = adminProfileService.uploadAvatar(adminId, file);

            if (avatarUrl != null) {
                log.info("头像上传成功: {}", avatarUrl);
                Map<String, String> response = Map.of("avatarUrl", avatarUrl);
                return ApiResponse.success("头像更新成功", response);
            } else {
                log.error("头像上传失败");
                return ApiResponse.error("头像上传失败");
            }
        } catch (Exception e) {
            log.error("头像上传失败:", e);
            return ApiResponse.error("头像上传失败: " + e.getMessage());
        }
    }


}