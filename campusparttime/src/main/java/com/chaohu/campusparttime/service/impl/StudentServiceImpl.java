package com.chaohu.campusparttime.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.ApplyRequest;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.*;
import com.chaohu.campusparttime.mapper.*;
import com.chaohu.campusparttime.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentMapper studentMapper;


    @Override
    public ApiResponse<Map<String, Object>> getStudentStats() {
        try {
            Map<String, Object> stats = new HashMap<>();

            Long totalStudents = studentMapper.countTotalStudents();
            Long todayNewStudents = studentMapper.countTodayNewStudents();
            List<Map<String, Object>> xueliDistribution = studentMapper.countStudentsByXueli();
            List<Map<String, Object>> xuexiaoDistribution = studentMapper.countStudentsByXuexiao();

            stats.put("totalStudents", totalStudents != null ? totalStudents : 0);
            stats.put("todayNewStudents", todayNewStudents != null ? todayNewStudents : 0);
            stats.put("xueliDistribution", xueliDistribution);
            stats.put("xuexiaoDistribution", xuexiaoDistribution);

            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取学生统计失败", e);
            return ApiResponse.error(500, "获取学生统计失败");
        }
    }

    @Override
    public ApiResponse<List<Student>> getAllStudents() {
        try {
            List<Student> students = studentMapper.findAllStudents();
            return ApiResponse.success(students);
        } catch (Exception e) {
            log.error("获取学生列表失败", e);
            return ApiResponse.error(500, "获取学生列表失败");
        }
    }

    @Override
    public ApiResponse<Student> getStudentById(Long id) {
        try {
            Student student = studentMapper.findStudentById(id);
            if (student != null) {
                return ApiResponse.success(student);
            } else {
                return ApiResponse.error(404, "学生不存在");
            }
        } catch (Exception e) {
            log.error("获取学生详情失败", e);
            return ApiResponse.error(500, "获取学生详情失败");
        }
    }

    @Override
    public ApiResponse<?> updateStudent(Long id, Map<String, Object> updates) {
        try {
            Student student = studentMapper.findStudentById(id);
            if (student == null) {
                return ApiResponse.error(404, "学生不存在");
            }

            // 更新字段逻辑
            if (updates.containsKey("xingming")) {
                student.setXingming((String) updates.get("xingming"));
            }
            if (updates.containsKey("xingbie")) {
                student.setXingbie((String) updates.get("xingbie"));
            }
            if (updates.containsKey("xueli")) {
                student.setXueli((String) updates.get("xueli"));
            }
            if (updates.containsKey("xuexiao")) {
                student.setXuexiao((String) updates.get("xuexiao"));
            }
            if (updates.containsKey("mobile")) {
                student.setMobile((String) updates.get("mobile"));
            }

            int result = studentMapper.updateById(student);
            if (result > 0) {
                return ApiResponse.success("更新成功");
            } else {
                return ApiResponse.error(500, "更新失败");
            }
        } catch (Exception e) {
            log.error("更新学生信息失败", e);
            return ApiResponse.error(500, "更新学生信息失败");
        }
    }

    @Override
    public ApiResponse<?> deleteStudent(Long id) {
        try {
            log.info("开始删除学生, ID: {}", id);

            // 先检查学生是否存在
            Student student = studentMapper.findStudentById(id);
            if (student == null) {
                log.warn("学生不存在, ID: {}", id);
                return ApiResponse.error(404, "学生不存在");
            }

            log.info("找到学生: {} ({})", student.getXingming(), student.getXuehao());

            int result = studentMapper.deleteById(id);
            log.info("删除操作结果: {}", result);

            if (result > 0) {
                log.info("删除学生成功, ID: {}, 姓名: {}", id, student.getXingming());
                return ApiResponse.success("删除成功");
            } else {
                log.error("删除操作返回0，但学生存在，可能数据库操作失败");
                return ApiResponse.error(500, "删除失败");
            }
        } catch (Exception e) {
            log.error("删除学生失败, ID: {}", id, e);
            return ApiResponse.error(500, "删除学生失败: " + e.getMessage());
        }
    }

    @Override
    public ApiResponse<List<Student>> searchStudents(String keyword, String xueli, String startDate, String endDate) {
        try {
            // 先获取所有学生
            List<Student> allStudents = studentMapper.findAllStudents();

            // 如果没有搜索条件，直接返回所有学生
            if (!StringUtils.hasText(keyword) && !StringUtils.hasText(xueli) &&
                    !StringUtils.hasText(startDate) && !StringUtils.hasText(endDate)) {
                return ApiResponse.success(allStudents);
            }

            // 在内存中过滤
            List<Student> filteredStudents = allStudents.stream()
                    .filter(student -> {
                        boolean matches = true;

                        // 关键词搜索（学号、姓名、学校）
                        if (StringUtils.hasText(keyword)) {
                            String kw = keyword.trim().toLowerCase();
                            matches = matches && (
                                    (student.getXuehao() != null && student.getXuehao().toLowerCase().contains(kw)) ||
                                            (student.getXingming() != null && student.getXingming().toLowerCase().contains(kw)) ||
                                            (student.getXuexiao() != null && student.getXuexiao().toLowerCase().contains(kw))
                            );
                        }

                        // 学历筛选
                        if (StringUtils.hasText(xueli)) {
                            matches = matches && xueli.trim().equals(student.getXueli());
                        }

                        // 注册时间范围筛选
                        if (StringUtils.hasText(startDate)) {
                            // 这里需要根据你的日期格式进行解析和比较
                            // 假设 addtime 是 LocalDateTime 或 String 类型
                            matches = matches && student.getAddtime() != null &&
                                    student.getAddtime().toString().compareTo(startDate.trim()) >= 0;
                        }
                        if (StringUtils.hasText(endDate)) {
                            matches = matches && student.getAddtime() != null &&
                                    student.getAddtime().toString().compareTo(endDate.trim()) <= 0;
                        }

                        return matches;
                    })
                    .collect(Collectors.toList());

            return ApiResponse.success(filteredStudents);
        } catch (Exception e) {
            log.error("搜索学生失败", e);
            return ApiResponse.error(500, "搜索学生失败");
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> deleteStudentsBatch(List<Long> studentIds) {
        try {
            log.info("开始批量删除学生, 学生ID列表: {}", studentIds);

            if (studentIds == null || studentIds.isEmpty()) {
                return ApiResponse.error(400, "请选择要删除的学生");
            }

            // 检查学生是否存在
            List<Long> notExistIds = new ArrayList<>();
            List<String> studentNames = new ArrayList<>();

            for (Long id : studentIds) {
                Student student = studentMapper.findStudentById(id);
                if (student == null) {
                    notExistIds.add(id);
                } else {
                    studentNames.add(student.getXingming() + "(" + student.getXuehao() + ")");
                }
            }

            if (!notExistIds.isEmpty()) {
                log.warn("部分学生不存在, ID列表: {}", notExistIds);
                return ApiResponse.error(404, "以下学生不存在，ID: " + notExistIds);
            }

            // 执行批量删除
            int result = studentMapper.deleteBatchIds(studentIds);

            if (result > 0) {
                log.info("批量删除学生成功, 删除数量: {}, 删除的学生: {}", result, studentNames);
                return ApiResponse.success("成功删除 " + result + " 名学生: " + String.join(", ", studentNames));
            } else {
                log.error("批量删除学生失败");
                return ApiResponse.error(500, "批量删除失败");
            }
        } catch (Exception e) {
            log.error("批量删除学生时发生异常", e);
            return ApiResponse.error(500, "批量删除失败: " + e.getMessage());
        }
    }
}

