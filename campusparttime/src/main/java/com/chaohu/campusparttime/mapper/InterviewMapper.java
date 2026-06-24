package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Interview;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface InterviewMapper extends BaseMapper<Interview> {


    /**
     * 根据学生学号统计面试邀请数量
     * @param xuehao 学生学号
     * @return 面试邀请数量
     */
    @Select("SELECT COUNT(*) FROM interview WHERE xuehao = #{xuehao}")
    Integer countByStudentXuehao(@Param("xuehao") String xuehao);

    @Select("SELECT COUNT(*) FROM interview WHERE xuehao = #{studentId} AND interview_status != 'cancelled'")
    Integer countByStudentId(@Param("studentId") String studentId);


    /**
     * 查询面试列表
     */
    @Select("<script>" +
            "SELECT * FROM interview " +
            "WHERE qiyezhanghao = #{qiyezhanghao} " +
            "<if test='xingming != null and xingming != \"\"'>" +
            " AND xingming LIKE CONCAT('%', #{xingming}, '%')" +
            "</if>" +
            "<if test='interview_status != null and interview_status != \"\"'>" +
            " AND interview_status = #{interviewStatus}" +
            "</if>" +
            "<if test='mianshiriqi != null and mianshiriqi != \"\"'>" +
            " AND DATE(mianshiriqi) = #{mianshiriqi}" +
            "</if>" +
            " ORDER BY mianshiriqi DESC " +
            "LIMIT #{pageNum}, #{pageSize}" +
            "</script>")
    List<Interview> selectInterviews(Map<String, Object> params);

    /**
     * 查询面试总数
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM interview " +
            "WHERE qiyezhanghao = #{qiyezhanghao} " +
            "<if test='xingming != null and xingming != \"\"'>" +
            " AND xingming LIKE CONCAT('%', #{xingming}, '%')" +
            "</if>" +
            "<if test='interview_status != null and interview_status != \"\"'>" +
            " AND interview_status = #{interviewStatus}" +
            "</if>" +
            "<if test='mianshiriqi != null and mianshiriqi != \"\"'>" +
            " AND DATE(mianshiriqi) = #{mianshiriqi}" +
            "</if>" +
            "</script>")
    Long selectInterviewCount(Map<String, Object> params);

    /**
     * 插入面试记录
     */
    @Insert("INSERT INTO interview (id, addtime, jianzhimingcheng, jianzhifengmian, jianzhifenlei, " +
            "qiyezhanghao, qiyemingcheng, fuzeren, mianshiriqi, mianshishijian, leixing, mianshididian, " +
            "xuehao, xingming, mobile, mianshibeizhu, caozuoriqi, interview_status, application_id) " +
            "VALUES (#{id}, #{addtime}, #{jianzhimingcheng}, #{jianzhifengmian}, #{jianzhifenlei}, " +
            "#{qiyezhanghao}, #{qiyemingcheng}, #{fuzeren}, #{mianshiriqi}, #{mianshishijian}, #{leixing}, " +
            "#{mianshididian}, #{xuehao}, #{xingming}, #{mobile}, #{mianshibeizhu}, #{caozuoriqi}, " +
            "#{interviewStatus}, #{applicationId})")
    int insertInterview(Interview interview);

    /**
     * 更新面试记录
     */
    @Update("UPDATE interview SET " +
            "mianshiriqi = #{mianshiriqi}, leixing = #{leixing}, mianshididian = #{mianshididian}, " +
            "mianshibeizhu = #{mianshibeizhu}, interview_status = #{interviewStatus} " +
            "WHERE id = #{id}")
    void updateInterview(Interview interview);

    @Select("SELECT jianzhifenlei FROM campus_parttime.job_application WHERE jianzhimingcheng = #{jianzhimingcheng}")
    List<String> selectJianzhifenlei(String jianzhimingcheng);
}