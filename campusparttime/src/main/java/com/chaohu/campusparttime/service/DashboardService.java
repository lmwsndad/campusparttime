package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.DashboardStatsVO;
import com.chaohu.campusparttime.dto.JobVO;
import com.chaohu.campusparttime.dto.dashBoarddto.*;

import java.util.List;
import java.util.Map;

public interface DashboardService {
    ApiResponse<Map<String, Object>> getDashboardStats();
    ApiResponse<Map<String, Object>> getSystemOverview();
    ApiResponse<Map<String, Object>> getChartData();

    /**
     * 获取学生统计数据
     * @param studentId 学生ID
     * @return 统计数据VO
     */
    DashboardStatsVO getStudentStats(Long studentId);

    /**
     * 获取推荐职位列表
     * @param studentId 学生ID
     * @return 推荐职位VO列表
     */
    List<JobVO> getRecommendJobs(Long studentId);

    /**
     * 申请职位
     * @param studentId 学生ID
     * @param jobId 职位ID
     * @return 是否申请成功
     */
    boolean applyJob(Long studentId, Long jobId);

    //----------------------------------------------
    /**
     * 获取企业仪表盘统计数据
     * @param qiyezhanghao 企业账号
     * @return 统计数据
     */
    DashboardStats getCompanyStats(String qiyezhanghao);

    /**
     * 获取投递趋势数据
     * @param qiyezhanghao 企业账号
     * @return 趋势数据
     */
    List<ApplicationTrend> getApplicationTrend(String qiyezhanghao);

    /**
     * 获取岗位分布数据
     * @param qiyezhanghao 企业账号
     * @return 分布数据
     */
    List<PositionDistribution> getPositionDistribution(String qiyezhanghao);

    /**
     * 获取最近投递记录
     * @param qiyezhanghao 企业账号
     * @param limit 限制条数
     * @return 最近投递列表
     */
    List<RecentApplication> getRecentApplications(String qiyezhanghao, Integer limit);

    /**
     * 获取待处理事项
     * @param qiyezhanghao 企业账号
     * @return 待处理事项列表
     */
    List<PendingTask> getPendingTasks(String qiyezhanghao);

    /**
     * 获取完整的仪表盘数据
     * @param qiyezhanghao 企业账号
     * @return 完整的仪表盘数据
     */
    Map<String, Object> getDashboardData(String qiyezhanghao);
}
