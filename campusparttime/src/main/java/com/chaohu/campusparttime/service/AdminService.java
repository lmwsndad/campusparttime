package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Admin;
import com.chaohu.campusparttime.entity.MessageBoard;

import java.util.List;
import java.util.Map;

public interface AdminService {

    Admin getAdminById(Long id);

    List<Admin> getAllAdmins();

    boolean saveOrUpdateAdmin(Admin admin);

    boolean deleteAdmin(Long id);

    Admin login(String username, String password);

}