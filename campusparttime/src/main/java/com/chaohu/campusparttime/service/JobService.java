package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.Job;
import java.util.List;
import java.util.Map;

public interface JobService {

    ApiResponse<Map<String, Object>> getJobStats();


    /**
     * 获取兼职列表
     */
    ApiResponse<?> getJobs(PageRequest pageRequest);

    /**
     * 获取兼职详情
     */
    ApiResponse<?> getJobDetail(Long jobId);

    /**
     * 申请兼职
     */
    ApiResponse<?> applyJob(Long jobId, String studentId);

    /**
     * 兼职职位服务接口
     */

        /**
         * 分页查询兼职职位
         * @param keyword 搜索关键词
         * @param status 状态
         * @param category 分类
         * @param startDate 开始日期
         * @param endDate 结束日期
         * @return 职位列表
         */
        List<Job> getJobsByCondition(String keyword, String status, String category,
                                     String startDate, String endDate);

        /**
         * 根据ID获取职位
         * @param id 职位ID
         * @return 职位信息
         */
        Job getJobById(Long id);

        /**
         * 更新职位状态
         * @param jobId 职位ID
         * @param status 状态
         * @return 是否成功
         */
        boolean updateJobStatus(Long jobId, String status);

        /**
         * 删除职位
         * @param jobId 职位ID
         * @return 是否成功
         */
        boolean deleteJob(Long jobId);

        /**
         * 获取职位申请数量
         * @param jobId 职位ID
         * @return 申请数量
         */
        Integer getApplicationCount(Long jobId);

        //------------------
    /**
     * 分页查询招聘信息
     */
    PageResult<Job> getJobList(Integer pageNum, Integer pageSize,
                               String jianzhimingcheng, String jianzhifenlei, String status);


    /**
     * 创建招聘信息
     */
    void createJob(Job job);

    /**
     * 更新招聘信息
     */
    void updateJob(Job job);



    /**
     * 根据企业账号查询招聘信息
     */
    List<Job> getJobsByCompany(String qiyezhanghao);

    List<Job> getCompanyJobs(String qiyezhanghao);
}
