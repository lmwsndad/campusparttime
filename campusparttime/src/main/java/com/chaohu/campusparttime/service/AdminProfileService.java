package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.entity.Admin;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface AdminProfileService {

    Admin getAdminProfile(Long id);

    boolean updateProfile(Admin admin);

    boolean changePassword(Long id, String oldPassword, String newPassword);

    Map<String, Object> getAdminInfo(Long id);

    String uploadAvatar(Long adminId, MultipartFile file);
}