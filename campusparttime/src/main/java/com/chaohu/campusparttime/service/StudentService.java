package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.ApplyRequest;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.*;

import java.util.List;
import java.util.Map;

public interface StudentService {


    ApiResponse<Map<String, Object>> getStudentStats();
    ApiResponse<List<Student>> getAllStudents();

    ApiResponse<Student> getStudentById(Long id);

    ApiResponse<?> updateStudent(Long id, Map<String, Object> updates);

    ApiResponse<?> deleteStudent(Long id);


    ApiResponse<List<Student>> searchStudents(String keyword, String xueli, String startDate, String endDate);

    ApiResponse<?> deleteStudentsBatch(List<Long> studentIds);
}