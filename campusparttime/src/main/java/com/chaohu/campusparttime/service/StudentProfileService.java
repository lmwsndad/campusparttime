// src/main/java/com/chaohu/campusparttime/service/StudentProfileService.java
package com.chaohu.campusparttime.service;

import org.springframework.stereotype.Service;

import java.util.Map;
@Service
public interface StudentProfileService {

    Map<String, Object> getStudentInfo(String studentId);

    Boolean updateStudentInfo(String studentId, Map<String, Object> updateData);

    Map<String, Object> getStudentStats(String studentId);

    Object getResumeList(String studentId);

    Object getApplicationRecords(String studentId);

    Boolean changePassword(String studentId, String oldPassword, String newPassword);

    String uploadAvatar(String studentId, String avatarUrl);
}