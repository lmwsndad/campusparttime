package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.entity.Admin;
import com.chaohu.campusparttime.mapper.AdminProfileMapper;
import com.chaohu.campusparttime.service.AdminProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
@Slf4j
@Service
@RequiredArgsConstructor
public class AdminProfileServiceImpl implements AdminProfileService {

    private final AdminProfileMapper adminProfileMapper;

    @Override
    public Admin getAdminProfile(Long id) {
        return adminProfileMapper.findById(id);
    }

    @Override
    public boolean updateProfile(Admin admin) {
        return adminProfileMapper.updateProfile(admin) > 0;
    }

    @Override
    public boolean changePassword(Long id, String oldPassword, String newPassword) {
        String currentPassword = adminProfileMapper.getPasswordById(id);

        // 直接比较，不进行二次加密
        System.out.println("数据库密码: " + currentPassword);
        System.out.println("前端传来的加密密码: " + oldPassword);
        System.out.println("是否匹配: " + currentPassword.equals(oldPassword));

        if (!currentPassword.equals(oldPassword)) {
            return false;
        }

        // 新密码直接使用前端加密后的值，不再重复加密
        return adminProfileMapper.updatePassword(id, newPassword) > 0;
    }

//    @Override
//    public Map<String, Object> getAdminInfo(Long id) {
//        Admin admin = adminProfileMapper.findById(id);
//        if (admin == null) {
//            return null;
//        }
//
//        Map<String, Object> info = new HashMap<>();
//        info.put("id", admin.getId());
//        info.put("username", admin.getUsername());
//        info.put("name", "系统管理员");
//        info.put("avatar", admin.getImage());
//        info.put("role", "admin");
//        info.put("status", "active");
//        info.put("lastLoginTime", admin.getAddtime());
//        info.put("registerTime", admin.getAddtime());
//
//        return info;
//    }

    @Override
    public Map<String, Object> getAdminInfo(Long adminId) {
        Admin admin = adminProfileMapper.findById(adminId);
        if (admin == null) {
            return null;
        }

        // 处理头像数据
        String avatar = admin.getImage();
        if (avatar == null || avatar.trim().isEmpty()) {
            // 使用默认头像
            avatar = "https://cube.elemecdn.com/3/7c/3ea6beec64369c2642b92c6726f1epng.png";
        } else if (avatar.startsWith("/uploads/")) {
            // 如果是相对路径，添加完整的访问路径
            // 获取当前服务的地址（可以根据实际情况调整）
            String baseUrl = getBaseUrl();
            avatar = baseUrl + avatar;
        }

        // 转换为Map返回给前端
        return Map.of(
                "id", admin.getId(),
                "username", admin.getUsername(),
                "avatar", avatar,
                "role", "admin",
                "status", "active",
                "addtime", admin.getAddtime() != null ? admin.getAddtime() : new Date()
        );
    }

    // 获取基础URL的方法
    private String getBaseUrl() {
        // 这里可以根据实际情况返回正确的base URL
        // 如果是开发环境，通常是 http://localhost:8080
        // 生产环境需要配置正确的域名
        return "http://localhost:8080";
    }


    @Override
    public String uploadAvatar(Long adminId, MultipartFile file) {
        try {
            // 使用项目根目录
            String projectRoot = System.getProperty("user.dir");
            String uploadDir = projectRoot + File.separator + "uploads" + File.separator + "avatars" + File.separator;

            log.info("上传目录: {}", uploadDir);

            // 创建上传目录
            File directory = new File(uploadDir);
            if (!directory.exists()) {
                boolean created = directory.mkdirs();
                if (!created) {
                    throw new RuntimeException("无法创建上传目录: " + uploadDir);
                }
            }

            // 生成文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename != null ?
                    originalFilename.substring(originalFilename.lastIndexOf(".")) : ".png";
            String fileName = "avatar_" + adminId + "_" + System.currentTimeMillis() + fileExtension;

            // 完整的文件路径
            String filePath = uploadDir + fileName;
            File dest = new File(filePath);

            log.info("保存文件到: {}", filePath);

            // 保存文件
            file.transferTo(dest);

            // 返回访问URL（相对路径）
            String avatarUrl = "/uploads/avatars/" + fileName;

            // 更新管理员头像信息
            Admin admin = new Admin();
            admin.setId(adminId);
            admin.setImage(avatarUrl);

            boolean updateResult = adminProfileMapper.updateById(admin) > 0;

            return updateResult ? avatarUrl : null;

        } catch (Exception e) {
            log.error("上传头像失败:", e);
            return null;
        }
    }


}