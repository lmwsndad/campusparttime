package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.JobApplication;
import java.util.List;
import java.util.Map;

public interface ApplicationService {

    ApiResponse<Map<String, Object>> getApplicationStats();

    /**
     * 查询投递列表
     * @param params 查询参数
     * @return 投递列表
     */
    List<JobApplication> getJobApplications(Map<String, Object> params);

    /**
     * 查询投递总数
     * @param params 查询参数
     * @return 总数
     */
    Long getJobApplicationCount(Map<String, Object> params);

    /**
     * 审核投递
     * @param jobApplication 投递信息
     */
    void auditApplication(JobApplication jobApplication);

    /**
     * 获取已通过审核的申请
     * @return 已通过审核的申请列表
     */
    List<JobApplication> getApprovedApplications(String qiyezhanghao);
}