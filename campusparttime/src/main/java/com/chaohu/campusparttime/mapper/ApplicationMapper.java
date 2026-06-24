package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.JobApplication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import java.util.List;
import java.util.Map;

@Mapper
public interface ApplicationMapper extends BaseMapper<JobApplication> {

    @Select("SELECT COUNT(*) FROM job_application WHERE DATE(toudiriqi) = CURDATE()")
    Long countTodayApplications();


    @Select("SELECT COUNT(*) as count FROM job_application")
    Long countTotalApplications();


    @Select("SELECT application_status, COUNT(*) as count FROM job_application GROUP BY application_status")
    List<Map<String, Object>> countApplicationsByStatus();

    @Select("SELECT sfsh, COUNT(*) as count FROM job_application GROUP BY sfsh")
    List<Map<String, Object>> countApplicationsBySfsh();

    @Select("SELECT jianzhifenlei, COUNT(*) as count FROM job_application GROUP BY jianzhifenlei")
    List<Map<String, Object>> countApplicationsByCategory();

    //-------------------------
    @Select("<script>" +
            "SELECT ja.*, s.xingming, s.xingbie, s.xueli, s.xuexiao, s.mobile " +
            "FROM job_application ja " +
            "LEFT JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.qiyezhanghao = #{qiyezhanghao} " +
            "<if test='jianzhimingcheng != null and jianzhimingcheng != \"\"'>" +
            " AND ja.jianzhimingcheng LIKE CONCAT('%', #{jianzhimingcheng}, '%')" +
            "</if>" +
            "<if test='xingming != null and xingming != \"\"'>" +
            " AND s.xingming LIKE CONCAT('%', #{xingming}, '%')" +
            "</if>" +
            "<if test='sfsh != null and sfsh != \"\"'>" +
            " AND ja.sfsh = #{sfsh}" +
            "</if>" +
            " ORDER BY ja.toudiriqi DESC " +
            "LIMIT #{pageNum}, #{pageSize}" +
            "</script>")
    List<JobApplication> selectJobApplications(Map<String, Object> params);

    /**
     * 查询投递总数 - 修复关联查询
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM job_application ja " +
            "LEFT JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.qiyezhanghao = #{qiyezhanghao} " +
            "<if test='jianzhimingcheng != null and jianzhimingcheng != \"\"'>" +
            " AND ja.jianzhimingcheng LIKE CONCAT('%', #{jianzhimingcheng}, '%')" +
            "</if>" +
            "<if test='xingming != null and xingming != \"\"'>" +
            " AND s.xingming LIKE CONCAT('%', #{xingming}, '%')" +
            "</if>" +
            "<if test='sfsh != null and sfsh != \"\"'>" +
            " AND ja.sfsh = #{sfsh}" +
            "</if>" +
            "</script>")
    Long selectJobApplicationCount(Map<String, Object> params);

    /**
     * 查询已通过审核的申请 - 修复关联查询
     */
    @Select("SELECT ja.*, s.xingming, s.xingbie, s.xueli, s.xuexiao, s.mobile " +
            "FROM job_application ja " +
            "LEFT JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.qiyezhanghao = #{qiyezhanghao} AND ja.sfsh = '是' " +
            "ORDER BY ja.toudiriqi DESC")
    List<JobApplication> selectApprovedApplications(@Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 更新审核状态
     */
    @Update("UPDATE job_application SET sfsh = #{sfsh}, application_status = #{applicationStatus} WHERE id = #{id}")
    void updateAuditStatus(JobApplication jobApplication);

//    /**
//     * 查询已通过审核的申请
//     */
//    @Select("SELECT ja.*, s.xingming, s.xingbie, s.xueli, s.xuexiao, s.mobile " +
//            "FROM job_application ja " +
//            "LEFT JOIN student s ON ja.xuehao = s.xuehao " +
//            "WHERE ja.qiyezhanghao = #{qiyezhanghao} AND ja.sfsh = '是'")
//    List<JobApplication> selectApprovedApplications();
}