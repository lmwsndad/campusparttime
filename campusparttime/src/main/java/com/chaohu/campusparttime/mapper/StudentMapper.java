package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Student;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper{

    @Select("SELECT * FROM student WHERE xuehao = #{xuehao}")
    Student selectByXuehao(@Param("xuehao") String xuehao);

    // 手动添加 insert 方法
    @Insert("INSERT INTO student (xuehao, mima, xingming, xingbie, xueli, xuexiao, mobile, addtime) " +
            "VALUES (#{xuehao}, #{mima}, #{xingming}, #{xingbie}, #{xueli}, #{xuexiao}, #{mobile}, #{addtime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertStudent(Student student);


    @Select("SELECT COUNT(*) FROM student WHERE mobile = #{mobile}")
    int countByMobile(@Param("mobile") String mobile);


    @Select("SELECT COUNT(*) as count FROM student")
    Long countTotalStudents();

    @Select("SELECT COUNT(*) as count FROM student WHERE DATE(addtime) = CURDATE()")
    Long countTodayNewStudents();

    @Select("SELECT xueli, COUNT(*) as count FROM student GROUP BY xueli")
    List<Map<String, Object>> countStudentsByXueli();

    @Select("SELECT xuexiao, COUNT(*) as count FROM student GROUP BY xuexiao")
    List<Map<String, Object>> countStudentsByXuexiao();

    @Select("SELECT * FROM student")
    List<Student> findAllStudents();

    @Select("SELECT * FROM student WHERE id = #{id}")
    Student findStudentById(Long id);



    // 单个删除学生
    @Delete("DELETE FROM student WHERE id = #{id}")
    int deleteById(Long id);

    // 批量删除学生
    @Delete("<script>" +
            "DELETE FROM student WHERE id IN " +
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int deleteBatchIds(@Param("ids") List<Long> ids);


    /**
     * 根据ID查询学生信息
     * @param id 学生ID
     * @return 学生信息
     */
    @Select("SELECT * FROM student WHERE id = #{id}")
    Student selectById(@Param("id") Long id);


    //----------------------

    @Select("SELECT id, addtime, xuehao, mima, xingming, xingbie, xueli, xuexiao, touxiang, mobile " +
            "FROM student WHERE xuehao = #{xuehao}")
    @ResultType(Map.class)
    Map<String, Object> selectByXuehao1(@Param("xuehao") String xuehao);

    @Update({"<script>",
            "UPDATE student SET ",
            "<if test='xingming != null'>xingming = #{xingming},</if>",
            "<if test='xingbie != null'>xingbie = #{xingbie},</if>",
            "<if test='xueli != null'>xueli = #{xueli},</if>",
            "<if test='xuexiao != null'>xuexiao = #{xuexiao},</if>",
            "<if test='mobile != null'>mobile = #{mobile},</if>",
            "xuehao = #{xuehao} ",
            "WHERE xuehao = #{xuehao}",
            "</script>"})
    int updateByXuehao(Map<String, Object> params);

    @Update("UPDATE student SET mima = #{newPassword} WHERE xuehao = #{xuehao}")
    int updatePassword(@Param("xuehao") String xuehao, @Param("newPassword") String newPassword);

    @Update("UPDATE student SET touxiang = #{avatarUrl} WHERE xuehao = #{xuehao}")
    int updateAvatar(@Param("xuehao") String xuehao, @Param("avatarUrl") String avatarUrl);

    @Select("select mobile from student where xingming = #{xingming}")
    String selectByMobile(String xuehao);

    @Select("SELECT ja.jianzhimingcheng, ja.jianzhifenlei, s.xuehao, s.xingming, s.mobile " +
            "FROM job_application ja " +
            "JOIN student s ON ja.xuehao = s.xuehao " +
            "WHERE ja.id = #{applicationId}")
    Map<String, Object> selectApplicationInfoById(@Param("applicationId") Long applicationId);


    /**
     * 根据ID更新学生信息
     */
    @Update("UPDATE student SET " +
            "xuehao = #{xuehao}, " +
            "mima = #{mima}, " +
            "xingming = #{xingming}, " +
            "xingbie = #{xingbie}, " +
            "xueli = #{xueli}, " +
            "xuexiao = #{xuexiao}, " +
            "touxiang = #{touxiang}, " +
            "mobile = #{mobile} " +
            "WHERE id = #{id}")
    int updateById(Student student);
}