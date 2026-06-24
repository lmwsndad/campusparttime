package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.JobApplication;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobApplicationMapper extends BaseMapper<JobApplication> {

    @Select("SELECT * FROM job_application WHERE qiyezhanghao = #{qiyezhanghao}")
    List<JobApplication> selectByCompanyAccount(@Param("qiyezhanghao") String qiyezhanghao);


    /**
     * 根据学生学号统计申请数量
     */
    @Select("SELECT COUNT(*) FROM job_application WHERE xuehao = #{xuehao}")
    Integer countByStudentXuehao(@Param("xuehao") String xuehao);

    /**
     * 检查是否已经申请过该职位
     */
    @Select("SELECT COUNT(*) FROM job_application WHERE jianzhimingcheng = " +
            "(SELECT jianzhimingcheng FROM job WHERE id = #{jobId}) AND xuehao = #{xuehao}")
    Integer checkApplicationExists(@Param("jobId") Long jobId, @Param("xuehao") String xuehao);

    @Select("SELECT COUNT(*) FROM job_application WHERE jianzhimingcheng = " +
            "(SELECT jianzhimingcheng FROM job WHERE id = #{jobId}) AND xuehao = #{xuehao}")
    Boolean checkApplicationExists1(@Param("jobId") Long jobId, @Param("xuehao") String xuehao);

    /**
     * 插入申请记录
     */
    @Insert("INSERT INTO job_application (id, addtime, jianzhimingcheng, jianzhifengmian, jianzhifenlei, " +
            "qiyezhanghao, xuehao, toudiriqi, sfsh, application_status) " +
            "VALUES (#{id}, NOW(), #{jianzhimingcheng}, #{jianzhifengmian}, #{jianzhifenlei}, " +
            "#{qiyezhanghao}, #{xuehao}, #{toudiriqi}, #{sfsh}, #{applicationStatus})")
    int insert(JobApplication application);

    //-------------
    @Select("SELECT COUNT(*) FROM job_application WHERE xuehao = #{studentId}")
    Integer countByStudentId(@Param("studentId") String studentId);

    @Select("SELECT ja.id, ja.jianzhimingcheng as jobTitle, c.qiyemingcheng as company, " +
            "ja.toudiriqi as applyTime, ja.application_status as status, " +
            "ja.jianzhifengmian, ja.jianzhifenlei, j.id as jobId " +
            "FROM job_application ja " +
            "LEFT JOIN job j ON ja.jianzhimingcheng = j.jianzhimingcheng " +
            "LEFT JOIN company c ON ja.qiyezhanghao = c.qiyezhanghao " +
            "WHERE ja.xuehao = #{studentId} " +
            "ORDER BY ja.toudiriqi DESC")
    @ResultType(List.class)
    List<Map<String, Object>> selectByStudentId(@Param("studentId") String studentId);
}