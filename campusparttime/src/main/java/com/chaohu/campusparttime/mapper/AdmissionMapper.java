package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Admission;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface AdmissionMapper {

    /**
     * 分页查询录取信息
     */
    @Select({
            "<script>",
            "SELECT a.* ",
            "FROM admission a WHERE a.qiyezhanghao IN (",
            "  SELECT qiyezhanghao FROM company WHERE id = #{companyId}",
            ")",
            "<if test='studentName != null and studentName != \"\"'>",
            " AND a.xingming LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='positionName != null and positionName != \"\"'>",
            " AND a.jianzhimingcheng LIKE CONCAT('%', #{positionName}, '%')",
            "</if>",
            "<if test='admissionDate != null and admissionDate != \"\"'>",
            " AND a.faburiqi = #{admissionDate}",
            "</if>",
            " ORDER BY a.faburiqi DESC, a.addtime DESC",
            " LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    List<Admission> selectAdmissionList(@Param("companyId") Long companyId,
                                        @Param("offset") int offset,
                                        @Param("pageSize") int pageSize,
                                        @Param("studentName") String studentName,
                                        @Param("positionName") String positionName,
                                        @Param("admissionDate") String admissionDate);

    /**
     * 获取录取详情
     */
    @Select("SELECT a.* FROM admission a WHERE a.id = #{id}")
    Admission selectById(@Param("id") Long id);
    /**
     * 统计录取信息数量
     */
    @Select({
            "<script>",
            "SELECT COUNT(*) FROM admission WHERE qiyezhanghao IN (",
            "  SELECT qiyezhanghao FROM company WHERE id = #{companyId}",
            ")",
            "<if test='studentName != null and studentName != \"\"'>",
            " AND xingming LIKE CONCAT('%', #{studentName}, '%')",
            "</if>",
            "<if test='positionName != null and positionName != \"\"'>",
            " AND jianzhimingcheng LIKE CONCAT('%', #{positionName}, '%')",
            "</if>",
            "<if test='admissionDate != null and admissionDate != \"\"'>",
            " AND faburiqi = #{admissionDate}",
            "</if>",
            "</script>"
    })
    Long countAdmissionList(@Param("companyId") Long companyId,
                            @Param("studentName") String studentName,
                            @Param("positionName") String positionName,
                            @Param("admissionDate") String admissionDate);

    /**
     * 查询可录取的学生（已通过面试的申请）
     */
    @Select({
            "SELECT DISTINCT ",
            "ja.id as applicationId, ",
            "s.id as studentId, ",
            "s.xingming as studentName, ",
            "s.xuehao, ",
            "ja.jianzhimingcheng as positionName, ",
            "ja.jianzhifenlei, ",
            "s.mobile as phone ",
            "FROM job_application ja ",
            "INNER JOIN student s ON ja.xuehao = s.xuehao ",
            "WHERE ja.qiyezhanghao IN (",
            "  SELECT qiyezhanghao FROM company WHERE id = #{companyId}",
            ") ",
            "AND ja.application_status = 'reviewed' ",
            "AND NOT EXISTS (",
            "  SELECT 1 FROM admission a ",
            "  WHERE a.xuehao = s.xuehao AND a.jianzhimingcheng = ja.jianzhimingcheng",
            ")"
    })
    List<Map<String, Object>> selectAvailableStudents(@Param("companyId") Long companyId);

    /**
     * 查询企业发布的岗位
     */
    @Select({
            "SELECT id, jianzhimingcheng FROM job WHERE qiyezhanghao IN (",
            "  SELECT qiyezhanghao FROM company WHERE id = #{companyId}",
            ") AND status = 'active'"
    })
    List<Map<String, Object>> selectPositionList(@Param("companyId") Long companyId);


    /**
     * 根据学生和岗位查询录取信息
     */
    @Select("SELECT * FROM admission WHERE xuehao = #{xuehao} AND jianzhimingcheng = #{positionName}")
    Admission selectByStudentAndPosition(@Param("xuehao") String xuehao,
                                         @Param("positionName") String positionName);

    /**
     * 根据申请ID获取申请信息
     */
    @Select("SELECT ja.xuehao, s.xingming as studentName, s.mobile as phone, " +
            "ja.jianzhimingcheng as positionName, ja.jianzhifenlei, ja.qiyezhanghao " +
            "FROM job_application ja " +
            "INNER JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.id = #{applicationId}")
    Map<String, Object> selectApplicationInfo(@Param("applicationId") Long applicationId);

    /**
     * 新增录取信息
     */
    @Insert("INSERT INTO admission (id, addtime, jianzhimingcheng, jianzhifenlei, " +
            "qiyezhanghao, qiyemingcheng, fuzeren, kaigongriqi, shangbandidian, " +
            "xuehao, xingming, mobile, faburiqi, admission_status, work_hours, performance_rating,work_content,remark,salary) " +
            "VALUES (#{id}, NOW(), #{jianzhimingcheng}, #{jianzhifenlei}, " +
            "#{qiyezhanghao}, #{qiyemingcheng}, #{fuzeren}, #{kaigongriqi}, #{shangbandidian}, " +
            "#{xuehao}, #{xingming}, #{mobile}, #{faburiqi}, #{admissionStatus}, #{workHours}, 0,#{workContent},#{remark},#{salary})")
    void insert(Admission admission);

    /**
     * 更新录取信息
     */
    @Update("UPDATE admission SET " +
            "kaigongriqi = #{kaigongriqi}, " +
            "shangbandidian = #{shangbandidian}, " +
            "work_hours = #{workHours}, " +
            "admission_status = #{admissionStatus} " +
            "WHERE id = #{id}")
    void update(Admission admission);

    /**
     * 更新状态
     */
    @Update("UPDATE admission SET admission_status = #{status} WHERE id = #{id}")
    void updateStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 根据学生学号统计录取通知数量
     */
    @Select("SELECT COUNT(*) FROM admission WHERE xuehao = #{xuehao}")
    Integer countByStudentXuehao(@Param("xuehao") String xuehao);

    @Select("SELECT COUNT(*) FROM admission WHERE xuehao = #{studentId}")
    Integer countByStudentId(@Param("studentId") String studentId);

    @Update("UPDATE job_application SET application_status = #{accepted} WHERE id = #{applicationId}")
    void updateApplicationStatus(Long applicationId, String accepted);

    @Update("UPDATE interview SET interview_status = #{completed} WHERE xuehao = #{xuehao} and jianzhimingcheng = #{jianzhimingcheng} and qiyezhanghao = #{qiyezhanghao}")
    void updateInterViewStatus(String xuehao,String jianzhimingcheng,String qiyezhanghao, String completed);
}