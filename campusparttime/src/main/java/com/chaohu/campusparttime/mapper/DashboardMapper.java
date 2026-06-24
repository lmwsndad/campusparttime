// DashboardMapper.java
package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.dto.dashBoarddto.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import java.util.List;

@Mapper
public interface DashboardMapper {

    /**
     * 获取企业统计数据
     * @param qiyezhanghao 企业账号
     * @return 统计数据
     */
    @Select("<script>" +
            "SELECT " +
            "  (SELECT COUNT(*) FROM job WHERE qiyezhanghao = #{qiyezhanghao} AND status = 'active') as recruitmentCount, " +
            "  (SELECT COUNT(*) FROM job_application WHERE qiyezhanghao = #{qiyezhanghao}) as applicationCount, " +
            "  (SELECT COUNT(*) FROM interview WHERE qiyezhanghao = #{qiyezhanghao} AND interview_status != 'cancelled') as interviewCount, " +
            "  (SELECT COUNT(*) FROM admission WHERE qiyezhanghao = #{qiyezhanghao}) as admissionCount, " +
            "  (SELECT COUNT(*) FROM job_application WHERE qiyezhanghao = #{qiyezhanghao} AND sfsh = '待审核') as pendingReviewCount, " +
            "  (SELECT COUNT(*) FROM interview WHERE qiyezhanghao = #{qiyezhanghao} AND interview_status = 'scheduled') as pendingInterviewCount" +
            "</script>")
    DashboardStats selectCompanyStats(@Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 获取最近7天的投递趋势数据
     * @param qiyezhanghao 企业账号
     * @return 趋势数据列表
     */
    @Select("<script>" +
            "SELECT DATE(toudiriqi) as date, COUNT(*) as count " +
            "FROM job_application " +
            "WHERE qiyezhanghao = #{qiyezhanghao} " +
            "  AND toudiriqi >= DATE_SUB(CURDATE(), INTERVAL 7 DAY) " +
            "GROUP BY DATE(toudiriqi) " +
            "ORDER BY date" +
            "</script>")
    List<ApplicationTrend> selectApplicationTrend(@Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 获取热门岗位分布
     * @param qiyezhanghao 企业账号
     * @return 岗位分布列表
     */
    @Select("<script>" +
            "SELECT ja.jianzhimingcheng as positionName, COUNT(*) as count " +
            "FROM job_application ja " +
            "WHERE ja.qiyezhanghao = #{qiyezhanghao} " +
            "GROUP BY ja.jianzhimingcheng " +
            "ORDER BY count DESC " +
            "LIMIT 5" +
            "</script>")
    List<PositionDistribution> selectPositionDistribution(@Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 获取最近投递记录
     * @param qiyezhanghao 企业账号
     * @param limit 限制条数
     * @return 最近投递列表
     */
    @Select("<script>" +
            "SELECT ja.id, s.xingming as studentName, ja.jianzhimingcheng as positionName, " +
            "       DATE_FORMAT(ja.addtime, '%Y-%m-%d %H:%i:%s') as applyTime " +
            "FROM job_application ja " +
            "LEFT JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.qiyezhanghao = #{qiyezhanghao} " +
            "ORDER BY ja.addtime DESC " +
            "LIMIT #{limit}" +
            "</script>")
    List<RecentApplication> selectRecentApplications(@Param("qiyezhanghao") String qiyezhanghao,
                                                     @Param("limit") Integer limit);

    /**
     * 获取待处理事项
     * @param qiyezhanghao 企业账号
     * @return 待处理事项列表
     */
    @Select("<script>" +
            "SELECT '投递' as type, COUNT(*) as count, '待审核的简历投递' as description " +
            "FROM job_application " +
            "WHERE qiyezhanghao = #{qiyezhanghao} AND sfsh = '待审核' " +
            "UNION ALL " +
            "SELECT '面试' as type, COUNT(*) as count, '待安排的面试' as description " +
            "FROM interview " +
            "WHERE qiyezhanghao = #{qiyezhanghao} AND interview_status = 'scheduled'" +
            "</script>")
    List<PendingTask> selectPendingTasks(@Param("qiyezhanghao") String qiyezhanghao);
}