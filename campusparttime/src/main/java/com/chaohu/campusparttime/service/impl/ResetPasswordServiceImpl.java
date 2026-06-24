package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.mapper.ResetPasswordMapper;
import com.chaohu.campusparttime.service.ResetPasswordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResetPasswordServiceImpl implements ResetPasswordService {

    private final ResetPasswordMapper resetPasswordMapper;

    // 初始密码
    private static final String INITIAL_PASSWORD = "123456";

    /**
     * MD5加密方法
     */
    private String md5Encrypt(String password) {
        try {
            // 创建MD5加密对象
            MessageDigest md = MessageDigest.getInstance("MD5");
            // 计算MD5值
            byte[] digest = md.digest(password.getBytes());
            // 转换为16进制字符串（32位小写）
            BigInteger bigInt = new BigInteger(1, digest);
            String md5Hash = bigInt.toString(16);

            // 补齐32位
            while (md5Hash.length() < 32) {
                md5Hash = "0" + md5Hash;
            }

            return md5Hash;
        } catch (NoSuchAlgorithmException e) {
            log.error("MD5加密失败", e);
            throw new RuntimeException("密码加密失败");
        }
    }

    @Override
    @Transactional
    public boolean resetStudentPassword(Long studentId) {
        try {
            log.info("开始重置用户密码，用户ID: {}", studentId);

            if (studentId == null) {
                throw new RuntimeException("用户ID不能为空");
            }

            // 使用MD5加密密码
            String encryptedPassword = md5Encrypt(INITIAL_PASSWORD);

            // 打印加密信息（用于调试）
            log.info("用户ID: {} 的明文密码: {}", studentId, INITIAL_PASSWORD);
            log.info("用户ID: {} 的MD5加密密码: {}", studentId, encryptedPassword);

            // 更新密码
            int result = resetPasswordMapper.resetStudentPassword(studentId, encryptedPassword);

            boolean success = result > 0;
            if (success) {
                log.info("用户密码重置成功，用户ID: {}", studentId);
            } else {
                log.warn("用户密码重置失败，未找到用户ID: {}", studentId);
            }

            return success;
        } catch (Exception e) {
            log.error("重置用户密码异常，用户ID: {}", studentId, e);
            throw new RuntimeException("重置密码失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public boolean resetConpanyPassword(Long companyId) {
        try {
            log.info("开始重置用户密码，用户ID: {}", companyId);

            if (companyId == null) {
                throw new RuntimeException("用户ID不能为空");
            }

            // 使用MD5加密密码
            String encryptedPassword = md5Encrypt(INITIAL_PASSWORD);

            // 打印加密信息（用于调试）
            log.info("用户ID: {} 的明文密码: {}", companyId, INITIAL_PASSWORD);
            log.info("用户ID: {} 的MD5加密密码: {}", companyId, encryptedPassword);

            // 更新密码
            int result = resetPasswordMapper.resetCompanyPassword(companyId, encryptedPassword);

            boolean success = result > 0;
            if (success) {
                log.info("用户密码重置成功，用户ID: {}", companyId);
            } else {
                log.warn("用户密码重置失败，未找到用户ID: {}", companyId);
            }

            return success;
        } catch (Exception e) {
            log.error("重置用户密码异常，用户ID: {}", companyId, e);
            throw new RuntimeException("重置密码失败: " + e.getMessage());
        }
    }

}