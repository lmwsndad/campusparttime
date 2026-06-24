package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.LoginRequest;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.RegisterRequest;

public interface AuthService {
    ApiResponse<?> login(LoginRequest loginRequest);
    ApiResponse<?> register(RegisterRequest registerRequest);
    ApiResponse<?> logout(String token);
    ApiResponse<?> changePassword(String username, String oldPassword, String newPassword, String role);
}