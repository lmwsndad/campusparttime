package com.chaohu.campusparttime.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
    public class RegisterRequest {
        @NotBlank(message = "用户名不能为空")
        private String username;

        @NotBlank(message = "密码不能为空")
        private String password;

        @NotBlank(message = "角色不能为空")
        private String role;
        private String gender;
        // 通用字段
        private String name;
        private String mobile;
        private String email;

        // 企业特有字段
        private String companyName;
        private String companyAddress;
        private String license;
}
