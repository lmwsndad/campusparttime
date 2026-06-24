package com.chaohu.campusparttime.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.chaohu.campusparttime.entity.Company;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface CompanyMapper{

    @Select("SELECT * FROM company WHERE qiyezhanghao = #{qiyezhanghao}")
    Company selectByQiyezhanghao(@Param("qiyezhanghao") String qiyezhanghao);


    @Update("UPDATE company SET sfsh = #{sfsh}, shhf = #{shhf} WHERE id = #{id}")
    int updateAuditStatus1(@Param("id") Long id, @Param("sfsh") String sfsh, @Param("shhf") String shhf);



    @Select("SELECT COUNT(*) as count FROM company")
    Long countTotalCompanies();

    @Select("SELECT COUNT(*) as count FROM company WHERE sfsh = '是'")
    Long countApprovedCompanies();

    @Select("SELECT COUNT(*) as count FROM company WHERE sfsh = '否' OR sfsh IS NULL")
    Long countPendingCompanies();

    @Select("SELECT COUNT(*) as count FROM company WHERE DATE(addtime) = CURDATE()")
    Long countTodayNewCompanies();

    // 查询企业列表（支持条件查询和分页）
    @Select("<script>" +
            "SELECT * FROM company " +
            "<where>" +
            "   <if test='qiyezhanghao != null and qiyezhanghao != \"\"'>" +
            "       AND qiyezhanghao LIKE CONCAT('%', #{qiyezhanghao}, '%')" +
            "   </if>" +
            "   <if test='qiyemingcheng != null and qiyemingcheng != \"\"'>" +
            "       AND qiyemingcheng LIKE CONCAT('%', #{qiyemingcheng}, '%')" +
            "   </if>" +
            "   <if test='sfsh != null and sfsh != \"\"'>" +
            "       AND sfsh = #{sfsh}" +
            "   </if>" +
            "</where>" +
            "ORDER BY addtime DESC " +
            "LIMIT #{offset}, #{pageSize}" +
            "</script>")
    List<Company> selectCompanies(@Param("qiyezhanghao") String qiyezhanghao,
                                  @Param("qiyemingcheng") String qiyemingcheng,
                                  @Param("sfsh") String sfsh,
                                  @Param("offset") Integer offset,
                                  @Param("pageSize") Integer pageSize);

    // 查询企业总数（支持条件查询）
    @Select("<script>" +
            "SELECT COUNT(*) FROM company " +
            "<where>" +
            "   <if test='qiyezhanghao != null and qiyezhanghao != \"\"'>" +
            "       AND qiyezhanghao LIKE CONCAT('%', #{qiyezhanghao}, '%')" +
            "   </if>" +
            "   <if test='qiyemingcheng != null and qiyemingcheng != \"\"'>" +
            "       AND qiyemingcheng LIKE CONCAT('%', #{qiyemingcheng}, '%')" +
            "   </if>" +
            "   <if test='sfsh != null and sfsh != \"\"'>" +
            "       AND sfsh = #{sfsh}" +
            "   </if>" +
            "</where>" +
            "</script>")
    Integer selectCompanyCount(@Param("qiyezhanghao") String qiyezhanghao,
                               @Param("qiyemingcheng") String qiyemingcheng,
                               @Param("sfsh") String sfsh);

    // 根据ID查询企业
    @Select("SELECT * FROM company WHERE id = #{id}")
    Company selectById(Long id);


    // 删除企业
    @Delete("DELETE FROM company WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * 查询企业审核列表
     */
    @Select("<script>" +
            "SELECT id, addtime, qiyezhanghao, qiyemingcheng, qiyedizhi, fuzeren," +
            "lianxishouji, qiyeyouxiang, yingyezhizhao, sfsh, shhf " +
            "FROM company WHERE 1=1 " +
            "<if test='qiyemingcheng != null and qiyemingcheng != \"\"'>" +
            " AND qiyemingcheng LIKE CONCAT('%', #{qiyemingcheng}, '%')" +
            "</if>" +
            "<if test='sfsh != null and sfsh != \"\"'>" +
            " AND sfsh = #{sfsh}" +
            "</if>" +
            "<if test='startDate != null and startDate != \"\"'>" +
            " AND DATE(addtime) &gt;= #{startDate}" +
            "</if>" +
            "<if test='endDate != null and endDate != \"\"'>" +
            " AND DATE(addtime) &lt;= #{endDate}" +
            "</if>" +
            "<if test='sortField != null and sortField != \"\"'>" +
            " ORDER BY ${sortField}" +
            "<if test='sortOrder != null and sortOrder != \"\"'>" +
            " ${sortOrder}" +
            "</if>" +
            "</if>" +
            " LIMIT #{offset}, #{limit}" +
            "</script>")
    List<Company> selectCompanyAudits(Map<String, Object> params);

    /**
     * 统计企业审核数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM company WHERE 1=1 " +
            "<if test='qiyemingcheng != null and qiyemingcheng != \"\"'>" +
            " AND qiyemingcheng LIKE CONCAT('%', #{qiyemingcheng}, '%')" +
            "</if>" +
            "<if test='sfsh != null and sfsh != \"\"'>" +
            " AND sfsh = #{sfsh}" +
            "</if>" +
            "<if test='startDate != null and startDate != \"\"'>" +
            " AND DATE(addtime) &gt;= #{startDate}" +
            "</if>" +
            "<if test='endDate != null and endDate != \"\"'>" +
            " AND DATE(addtime) &lt;= #{endDate}" +
            "</if>" +
            "</script>")
    Long countCompanyAudits(Map<String, Object> params);

    /**
     * 更新审核状态
     */
    @Update("UPDATE company SET sfsh = #{sfsh}, shhf = #{shhf} WHERE id = #{id}")
    void updateAuditStatus(Company company);

    /**
     * 根据审核状态统计数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM company" +
            "<if test='sfsh != null'>" +
            " WHERE sfsh = #{sfsh}" +
            "</if>" +
            "</script>")
    Long countByAuditStatus(@Param("sfsh") String sfsh);



    /**
     * 根据用户ID查询企业信息
     */
    @Select("SELECT id, qiyezhanghao, qiyemingcheng, fuzeren, qiyedizhi, qiyeyouxiang, lianxishouji, sfsh " +
            "FROM company WHERE id = #{userId}")
    Company selectByUserId(@Param("userId") Long userId);


    /**
     * 验证投递记录是否属于指定企业
     */
    @Select("SELECT COUNT(*) FROM job_application WHERE id = #{applicationId} AND qiyezhanghao = #{qiyezhanghao}")
    int countApplicationByCompany(@Param("applicationId") Long applicationId, @Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 验证面试记录是否属于指定企业
     */
    @Select("SELECT COUNT(*) FROM interview WHERE id = #{interviewId} AND qiyezhanghao = #{qiyezhanghao}")
    int countInterviewByCompany(@Param("interviewId") Long interviewId, @Param("qiyezhanghao") String qiyezhanghao);


    /**
     * 根据企业账号查询
     */
    @Select("SELECT * FROM company WHERE qiyezhanghao = #{qiyezhanghao}")
    Company selectByAccount(@Param("qiyezhanghao") String qiyezhanghao);

    /**
     * 更新企业信息
     */
    @Update("UPDATE company SET " +
            "qiyemingcheng = #{qiyemingcheng}, " +
            "qiyedizhi = #{qiyedizhi}, " +
            "fuzeren = #{fuzeren}, " +
            "qiyeyouxiang = #{qiyeyouxiang}, " +
            "lianxishouji = #{lianxishouji}, " +
            "sfsh = #{sfsh}, " +
            "shhf = #{shhf} " +
            "WHERE id = #{id}")
    void update(Company company);

    /**
     * 更新密码
     */
    @Update("UPDATE company SET mima = #{password} WHERE id = #{companyId}")
    void updatePassword(@Param("companyId") Long companyId, @Param("password") String password);

    /**
     * 更新营业执照
     */
    @Update("UPDATE company SET yingyezhizhao = #{licenseUrl} WHERE id = #{companyId}")
    void updateLicense(@Param("companyId") Long companyId, @Param("licenseUrl") String licenseUrl);

    @Select("select sfsh from company where qiyezhanghao = #{userRole}")
    String selectStatus(String userRole);


    /**
     * 插入企业信息
     */
    @Insert("INSERT INTO company (id, addtime, qiyezhanghao, mima, qiyemingcheng, " +
            "qiyedizhi, fuzeren, qiyeyouxiang, lianxishouji, yingyezhizhao, sfsh, shhf) " +
            "VALUES (#{id}, #{addtime}, #{qiyezhanghao}, #{mima}, #{qiyemingcheng}, " +
            "#{qiyedizhi}, #{fuzeren}, #{qiyeyouxiang}, #{lianxishouji}, #{yingyezhizhao}, #{sfsh}, #{shhf})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Company company);

    /**
     * 根据ID更新企业信息
     */
    @Update("UPDATE company SET " +
            "qiyezhanghao = #{qiyezhanghao}, " +
            "mima = #{mima}, " +
            "qiyemingcheng = #{qiyemingcheng}, " +
            "qiyedizhi = #{qiyedizhi}, " +
            "fuzeren = #{fuzeren}, " +
            "qiyeyouxiang = #{qiyeyouxiang}, " +
            "lianxishouji = #{lianxishouji}, " +
            "yingyezhizhao = #{yingyezhizhao}, " +
            "sfsh = #{sfsh}, " +
            "shhf = #{shhf} " +
            "WHERE id = #{id}")
    int updateById(Company company);
}