package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.mapper.StudentMapper;
import com.chaohu.campusparttime.mapper.JobApplicationMapper;
import com.chaohu.campusparttime.mapper.InterviewMapper;
import com.chaohu.campusparttime.mapper.AdmissionMapper;
import com.chaohu.campusparttime.service.StudentProfileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentProfileServiceImpl implements StudentProfileService {

    private final StudentMapper studentMapper;
    private final JobApplicationMapper jobApplicationMapper;
    private final InterviewMapper interviewMapper;
    private final AdmissionMapper admissionMapper;

    @Override
    public Map<String, Object> getStudentInfo(String studentId) {
        log.info("获取学生信息，学号：{}", studentId);
        Map<String, Object> student = studentMapper.selectByXuehao1(studentId);
        if (student == null) {
            throw new RuntimeException("学生信息不存在");
        }

        // 添加角色信息
        student.put("role", "student");
        return student;
    }

    @Override
    public Boolean updateStudentInfo(String studentId, Map<String, Object> updateData) {
        log.info("更新学生信息，学号：{}", studentId);
        updateData.put("xuehao", studentId);
        int result = studentMapper.updateByXuehao(updateData);
        return result > 0;
    }

    @Override
    public Map<String, Object> getStudentStats(String studentId) {
        log.info("获取学生统计信息，学号：{}", studentId);
        Map<String, Object> stats = new HashMap<>();

        // 获取申请职位数量
        Integer applicationCount = jobApplicationMapper.countByStudentId(studentId);
        stats.put("applicationCount", applicationCount != null ? applicationCount : 0);

        // 获取面试邀请数量
        Integer interviewCount = interviewMapper.countByStudentId(studentId);
        stats.put("interviewCount", interviewCount != null ? interviewCount : 0);

        // 获取录取通知数量
        Integer offerCount = admissionMapper.countByStudentId(studentId);
        stats.put("offerCount", offerCount != null ? offerCount : 0);

        // 收藏职位数量（需要扩展收藏表，这里暂时返回0）
        stats.put("favoriteCount", 0);

        return stats;
    }

    @Override
    public Object getResumeList(String studentId) {
        log.info("获取简历列表，学号：{}", studentId);
        // 这里暂时返回空列表，实际需要简历表支持
        return List.of(
                Map.of(
                        "id", 1,
                        "title", "前端开发工程师简历",
                        "updateTime", "2024-01-15 10:30",
                        "completeness", 85,
                        "isDefault", true
                ),
                Map.of(
                        "id", 2,
                        "title", "校园推广专员简历",
                        "updateTime", "2024-01-10 14:20",
                        "completeness", 70,
                        "isDefault", false
                )
        );
    }

    @Override
    public Object getApplicationRecords(String studentId) {
        log.info("获取申请记录，学号：{}", studentId);
        return jobApplicationMapper.selectByStudentId(studentId);
    }

    @Override
    public Boolean changePassword(String studentId, String oldPassword, String newPassword) {
        log.info("修改密码，学号：{}", studentId);
        log.info("接收到的原密码(MD5): {}", oldPassword);
        log.info("接收到的新密码(MD5): {}", newPassword);

        try {
            // 验证原密码
            Map<String, Object> student = studentMapper.selectByXuehao1(studentId);
            if (student == null) {
                throw new RuntimeException("学生信息不存在");
            }

            String storedPassword = (String) student.get("mima");
            log.info("数据库中存储的密码(MD5): {}", storedPassword);

            // 直接比较MD5值
            if (!storedPassword.equals(oldPassword)) {
                log.error("密码不匹配: 数据库MD5={}, 输入MD5={}", storedPassword, oldPassword);
                throw new RuntimeException("原密码错误");
            }

            // 更新密码（存储MD5加密后的值）
            int result = studentMapper.updatePassword(studentId, newPassword);

            if (result > 0) {
                log.info("密码修改成功，学号：{}", studentId);
                return true;
            } else {
                log.error("密码修改失败，学号：{}", studentId);
                return false;
            }
        } catch (Exception e) {
            log.error("修改密码异常，学号：{}，错误：{}", studentId, e.getMessage());
            throw new RuntimeException("修改密码失败：" + e.getMessage());
        }
    }

    @Override
    public String uploadAvatar(String studentId, String avatarUrl) {
        log.info("上传头像，学号：{}", studentId);
        int result = studentMapper.updateAvatar(studentId, avatarUrl);
        if (result > 0) {
            return avatarUrl;
        }
        throw new RuntimeException("头像上传失败");
    }
}