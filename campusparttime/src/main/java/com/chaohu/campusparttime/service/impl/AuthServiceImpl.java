package com.chaohu.campusparttime.service.impl;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.chaohu.campusparttime.service.AuthService;
import com.chaohu.campusparttime.dto.*;
import com.chaohu.campusparttime.entity.*;
import com.chaohu.campusparttime.mapper.*;
import com.chaohu.campusparttime.util.JwtUtil;
import com.chaohu.campusparttime.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final StudentMapper studentMapper;
    private final CompanyMapper companyMapper;
    private final AdminMapper adminMapper;
    private final JwtUtil jwtUtil;

    @Override
    public ApiResponse<?> login(LoginRequest loginRequest) {
        String username = loginRequest.getUsername();
        String password = loginRequest.getPassword();
        String role = loginRequest.getRole();

        Object user = null;
        Long userId = null;
        String dbPassword = null;
        String userRole = "ROLE_" + role.toUpperCase();
        String name = "";
        String avatar = "";

        switch (role) {
            case "student":
                Student student = studentMapper.selectByXuehao(username);
                if (student != null) {
                    user = student;
                    userId = student.getId();
                    dbPassword = student.getMima();
                    name = student.getXingming();
                    avatar = student.getTouxiang();
                }
                break;
            case "company":
                Company company = companyMapper.selectByQiyezhanghao(username);
                if (company != null) {
                    user = company;
                    userId = company.getId();
                    dbPassword = company.getMima();
                    name = company.getQiyemingcheng();
                    if (!"是".equals(company.getSfsh())) {
                        throw BusinessException.of("企业账号尚未通过审核，请联系管理员");
                    }
                }
                break;
            case "admin":
                Admin admin = adminMapper.selectByUsername(username);
                if (admin != null) {
                    user = admin;
                    userId = admin.getId();
                    dbPassword = admin.getPassword();
                    name = admin.getUsername();
                    avatar = admin.getImage();
                }
                break;
            default:
                throw BusinessException.of("不支持的登录角色");
        }

        if (user == null) {
            throw BusinessException.INVALID_CREDENTIALS;
        }

        // 对输入的密码进行MD5加密后比较
        String encryptedPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        if (!dbPassword.equals(encryptedPassword)) {
            throw BusinessException.INVALID_CREDENTIALS;
        }

        String token = jwtUtil.generateToken(username, userRole, userId);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("username", username);
        data.put("role", role);
        data.put("userId", userId);
        data.put("name", name);
        data.put("avatar", avatar);

        return ApiResponse.success("登录成功", data);
    }

    @Override
    public ApiResponse<?> register(RegisterRequest registerRequest) {
        String role = registerRequest.getRole();

        switch (role) {
            case "student":
                return registerStudent(registerRequest);
            case "company":
                return registerCompany(registerRequest);
            default:
                throw BusinessException.of("不支持的注册角色");
        }
    }

    private ApiResponse<?> registerStudent(RegisterRequest request) {
        // 检查账号是否已存在
        Student existing = studentMapper.selectByXuehao(request.getUsername());
        if (existing != null) {
            throw BusinessException.of("账号已存在");
        }

        // 检查手机号是否已存在
        String mobile = request.getMobile();
        if (mobile != null && !mobile.trim().isEmpty()) {
            int mobileCount = studentMapper.countByMobile(mobile);
            if (mobileCount > 0) {
                throw BusinessException.of("手机号已存在");
            }
        } else {
            // 手机号为必填，如果为空抛出异常
            throw BusinessException.of("手机号不能为空");
        }

        Student student = new Student();
        student.setId(IdWorker.getId());
        student.setAddtime(LocalDateTime.now());
        student.setXuehao(request.getUsername());

        // 对密码进行MD5加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(request.getPassword().getBytes());
        student.setMima(encryptedPassword);

        student.setXingming(request.getName() != null ? request.getName() : request.getUsername());

        // 设置性别
        student.setXingbie(request.getGender() != null ? request.getGender() : "男");

        student.setXueli("本科");
        student.setXuexiao("巢湖学院");

        // 重要：设置手机号，字段名是 mobile
        student.setMobile(mobile);

        student.setTouxiang(""); // 设置默认头像为空

        try {
            int result = studentMapper.insertStudent(student);
            if (result > 0) {
                return ApiResponse.success("学生注册成功");
            } else {
                throw BusinessException.OPERATION_FAILED;
            }
        } catch (Exception e) {
            e.printStackTrace(); // 打印详细错误信息
            throw BusinessException.of("注册失败：" + e.getMessage());
        }
    }

    private ApiResponse<?> registerCompany(RegisterRequest request) {
        // 检查企业账号是否已存在
        Company existing = companyMapper.selectByQiyezhanghao(request.getUsername());
        if (existing != null) {
            throw BusinessException.of("企业账号已存在");
        }

        // 检查手机号是否已存在
        String mobile = request.getMobile();
        if (mobile != null && !mobile.trim().isEmpty()) {
            // 可以直接检查手机号是否重复（因为 lianxishouji 字段有唯一索引）
            Company existingByPhone = companyMapper.selectByAccount(request.getUsername());
            if (existingByPhone != null && existingByPhone.getLianxishouji() != null
                    && existingByPhone.getLianxishouji().equals(mobile)) {
                throw BusinessException.of("联系电话已存在");
            }
        } else {
            throw BusinessException.of("联系电话不能为空");
        }

        Company company = new Company();
        company.setId(IdWorker.getId());
        company.setAddtime(LocalDateTime.now());
        company.setQiyezhanghao(request.getUsername());

        // 对密码进行MD5加密
        String encryptedPassword = DigestUtils.md5DigestAsHex(request.getPassword().getBytes());
        company.setMima(encryptedPassword);

        company.setQiyemingcheng(request.getCompanyName() != null ? request.getCompanyName() : request.getUsername());
        company.setQiyedizhi(request.getCompanyAddress());
        company.setFuzeren(request.getName());
        company.setQiyeyouxiang(request.getEmail());
        company.setLianxishouji(mobile); // 设置联系电话
        company.setYingyezhizhao("");
        company.setSfsh("否");
        company.setShhf("待提交审核材料");

        try {
            int result = companyMapper.insert(company);
            if (result > 0) {
                return ApiResponse.success("企业注册成功，请等待管理员审核");
            } else {
                throw BusinessException.OPERATION_FAILED;
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw BusinessException.of("注册失败：" + e.getMessage());
        }
    }

    @Override
    public ApiResponse<?> logout(String token) {
        // 在实际项目中，这里可以将token加入黑名单
        // 这里简单返回成功
        return ApiResponse.success("退出登录成功");
    }

    @Override
    public ApiResponse<?> changePassword(String username, String oldPassword, String newPassword, String role) {
        // 验证新密码长度
        if (newPassword == null || newPassword.length() < 6) {
            throw BusinessException.of("新密码长度不能少于6位");
        }

        switch (role) {
            case "student":
                Student student = studentMapper.selectByXuehao(username);
                if (student == null) {
                    throw BusinessException.of("用户不存在");
                }

                // 验证原密码（MD5加密后比较）
                String encryptedOldPassword = DigestUtils.md5DigestAsHex(oldPassword.getBytes());
                if (!student.getMima().equals(encryptedOldPassword)) {
                    throw BusinessException.of("原密码错误");
                }

                // 设置新密码（MD5加密）
                String encryptedNewPassword = DigestUtils.md5DigestAsHex(newPassword.getBytes());
                student.setMima(encryptedNewPassword);
                studentMapper.updateById(student);
                break;

            case "company":
                Company company = companyMapper.selectByQiyezhanghao(username);
                if (company == null) {
                    throw BusinessException.of("企业不存在");
                }

                // 验证原密码
                String encryptedOldPassword2 = DigestUtils.md5DigestAsHex(oldPassword.getBytes());
                if (!company.getMima().equals(encryptedOldPassword2)) {
                    throw BusinessException.of("原密码错误");
                }

                // 设置新密码
                String encryptedNewPassword2 = DigestUtils.md5DigestAsHex(newPassword.getBytes());
                company.setMima(encryptedNewPassword2);
                companyMapper.updateById(company);
                break;

            case "admin":
                Admin admin = adminMapper.selectByUsername(username);
                if (admin == null) {
                    throw BusinessException.of("管理员不存在");
                }

                String encryptedOldPassword3 = DigestUtils.md5DigestAsHex(oldPassword.getBytes());
                if (!admin.getPassword().equals(encryptedOldPassword3)) {
                    throw BusinessException.of("原密码错误");
                }

                String encryptedNewPassword3 = DigestUtils.md5DigestAsHex(newPassword.getBytes());
                admin.setPassword(encryptedNewPassword3);
                adminMapper.updateById(admin);
                break;

            default:
                throw BusinessException.of("不支持的账户类型");
        }
        return ApiResponse.success("密码修改成功");
    }
}