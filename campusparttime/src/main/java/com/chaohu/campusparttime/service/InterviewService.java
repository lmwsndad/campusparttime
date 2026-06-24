package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.Interview;
import java.util.List;
import java.util.Map;

public interface InterviewService {
    /**
     * 创建面试
     * @param interview 面试信息
     * @return 创建结果
     */
    ApiResponse<?> createInterview(Interview interview);

    /**
     * 查询面试列表
     * @param params 查询参数
     * @return 面试列表
     */
    List<Interview> getInterviews(Map<String, Object> params);

    /**
     * 查询面试总数
     * @param params 查询参数
     * @return 总数
     */
    Long getInterviewCount(Map<String, Object> params);

    /**
     * 更新面试
     * @param interview 面试信息
     */
    void updateInterview(Interview interview);
}