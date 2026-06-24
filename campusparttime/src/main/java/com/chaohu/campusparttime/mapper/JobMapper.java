package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.Job;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

@Mapper
public interface JobMapper extends BaseMapper<Job> {

    /**
     * 分页查询兼职
     */

    List<Job> selectByPage(@Param("offset") int offset,
                           @Param("size") int size,
                           @Param("category") String category,
                           @Param("keyword") String keyword);



    @Select("SELECT * FROM job WHERE jianzhifenlei = #{category} AND status = 'active' ORDER BY faburiqi DESC")
    List<Job> selectByCategory(@Param("category") String category);


    /**
     * 按分类和关键词搜索兼职
     */
    @Select("SELECT * FROM job WHERE jianzhifenlei = #{category} " +
            "AND (jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') " +
            "OR zhize LIKE CONCAT('%', #{keyword}, '%') " +
            "OR jianzhidizhi LIKE CONCAT('%', #{keyword}, '%')) " +
            "AND status = 'active' ORDER BY faburiqi DESC")
    List<Job> selectByCategoryAndKeyword(@Param("category") String category,
                                         @Param("keyword") String keyword);

    /**
     * 按关键词搜索兼职
     */
    @Select("SELECT * FROM job WHERE (jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') " +
            "OR zhize LIKE CONCAT('%', #{keyword}, '%') " +
            "OR jianzhidizhi LIKE CONCAT('%', #{keyword}, '%')) " +
            "AND status = 'active' ORDER BY faburiqi DESC")
    List<Job> selectByKeyword(@Param("keyword") String keyword);

    /**
     * 获取所有活跃的兼职
     */
    @Select("SELECT * FROM job WHERE status = 'active' ORDER BY faburiqi DESC")
    List<Job> selectAllActiveJobs();



    @Select("SELECT COUNT(*) as count FROM job")
    Long countTotalJobs();

    @Select("SELECT COUNT(*) as count FROM job WHERE status = 'active'")
    Long countActiveJobs();

    @Select("SELECT COUNT(*) as count FROM job WHERE status = 'active'")
    Integer countActiveJobs1();

    @Select("SELECT COUNT(*) as count FROM job WHERE status = 'pending'")
    Long countPendingJobs();

    @Select("SELECT COUNT(*) as count FROM job WHERE DATE(addtime) = CURDATE()")
    Long countTodayNewJobs();

    @Select("SELECT jianzhifenlei, COUNT(*) as count FROM job GROUP BY jianzhifenlei")
    List<Map<String, Object>> countJobsByCategory();

    /**
     * 兼职职位Mapper接口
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
    @Select("<script>" +
            "SELECT j.*, c.qiyemingcheng as company_name " +
            "FROM job j LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (j.jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') " +
            "        OR c.qiyemingcheng LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "<if test='status != null and status != \"\"'>" +
            "   AND j.status = #{status} " +
            "</if>" +
            "<if test='category != null and category != \"\"'>" +
            "   AND j.jianzhifenlei = #{category} " +
            "</if>" +
            "<if test='startDate != null and startDate != \"\"'>" +
            "   AND j.faburiqi >= #{startDate} " +
            "</if>" +
            "<if test='endDate != null and endDate != \"\"'>" +
            "   AND j.faburiqi &lt;= #{endDate} " +
            "</if>" +
            "ORDER BY j.addtime DESC" +
            "</script>")
    List<Job> findJobsByCondition(@Param("keyword") String keyword,
                                  @Param("status") String status,
                                  @Param("category") String category,
                                  @Param("startDate") String startDate,
                                  @Param("endDate") String endDate);

    /**
     * 根据ID查询职位
     * @param id 职位ID
     * @return 职位信息
     */
    @Select("SELECT j.*, c.qiyemingcheng as company_name FROM job j " +
            "LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.id = #{id}")
    Job findById(Long id);

    /**
     * 插入新职位
     * @param job 职位信息
     * @return 影响行数
     */
    @Insert("INSERT INTO job (id, jianzhimingcheng, jianzhifengmian, jianzhifenlei, " +
            "xueliyaoqiu, zhaopinrenshu, zhize, jianzhidizhi, xinchoudaiyu, " +
            "zhiweiyaoqiu, qiyezhanghao, faburiqi, addtime, status) " +
            "VALUES (#{id}, #{jianzhimingcheng}, #{jianzhifengmian}, #{jianzhifenlei}, " +
            "#{xueliyaoqiu}, #{zhaopinrenshu}, #{zhize}, #{jianzhidizhi}, #{xinchoudaiyu}, " +
            "#{zhiweiyaoqiu}, #{qiyezhanghao}, #{faburiqi}, #{addtime}, #{status})")
    int insert(Job job);

    /**
     * 更新职位
     * @param job 职位信息
     * @return 影响行数
     */
    @Update("UPDATE job SET jianzhimingcheng = #{jianzhimingcheng}, " +
            "jianzhifengmian = #{jianzhifengmian}, jianzhifenlei = #{jianzhifenlei}, " +
            "xueliyaoqiu = #{xueliyaoqiu}, zhaopinrenshu = #{zhaopinrenshu}, " +
            "zhize = #{zhize}, jianzhidizhi = #{jianzhidizhi}, xinchoudaiyu = #{xinchoudaiyu}, " +
            "zhiweiyaoqiu = #{zhiweiyaoqiu}, faburiqi = #{faburiqi}, status = #{status} " +
            "WHERE id = #{id}")
    int update(Job job);

    /**
     * 删除职位
     * @param id 职位ID
     * @return 影响行数
     */
    @Delete("DELETE FROM job WHERE id = #{id}")
    int delete(Long id);

    /**
     * 更新职位状态
     * @param id 职位ID
     * @param status 状态
     * @return 影响行数
     */
    @Update("UPDATE job SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Long id, @Param("status") String status);

    /**
     * 统计每个职位的申请数量
     * @param jobId 职位ID
     * @return 申请数量
     */
    @Select("SELECT COUNT(*) FROM job_application WHERE jianzhimingcheng = " +
            "(SELECT jianzhimingcheng FROM job WHERE id = #{jobId})")
    Integer countApplicationsByJobId(Long jobId);

    @Select("SELECT * FROM job WHERE qiyezhanghao = #{qiyezhanghao}")
    List<Job> selectByCompanyAccount(String qiyezhanghao);

    /**
     * 查询职位审核列表 - 返回完整字段
     */
    @Select({"<script>",
            "SELECT ",
            "j.id, ",
            "j.jianzhimingcheng, ",
            "j.jianzhifengmian, ",
            "j.jianzhifenlei, ",
            "j.xueliyaoqiu, ",
            "j.zhaopinrenshu, ",
            "j.zhize, ",
            "j.jianzhidizhi, ",
            "j.xinchoudaiyu, ",
            "j.zhiweiyaoqiu, ",
            "j.qiyezhanghao, ",
            "j.faburiqi, ",
            "j.addtime, ",
            "j.status, ",
            "c.qiyemingcheng, ",
            "(SELECT COUNT(*) FROM job_application ja WHERE ja.jianzhimingcheng = j.jianzhimingcheng) as applicationCount ",
            "FROM job j ",
            "LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao ",
            "WHERE 1=1 ",
            "<if test='keyword != null and keyword != \"\"'>",
            " AND (j.jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') OR j.qiyezhanghao LIKE CONCAT('%', #{keyword}, '%'))",
            "</if>",
            "<if test='status != null and status != \"\"'>",
            " AND j.status = #{status}",
            "</if>",
            "<if test='jianzhifenlei != null and jianzhifenlei != \"\"'>",
            " AND j.jianzhifenlei = #{jianzhifenlei}",
            "</if>",
            "<if test='startDate != null and startDate != \"\"'>",
            " AND DATE(j.faburiqi) &gt;= #{startDate}",
            "</if>",
            "<if test='endDate != null and endDate != \"\"'>",
            " AND DATE(j.faburiqi) &lt;= #{endDate}",
            "</if>",
            " ORDER BY j.id DESC ",
            " LIMIT #{offset}, #{limit}",
            "</script>"})
    List<Map<String, Object>> selectJobAudits(Map<String, Object> params);

    /**
     * 统计职位审核数量
     */
    @Select({"<script>",
            "SELECT COUNT(*) FROM job j WHERE 1=1",
            "<if test='keyword != null and keyword != \"\"'>",
            " AND (j.jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') OR j.qiyezhanghao LIKE CONCAT('%', #{keyword}, '%'))",
            "</if>",
            "<if test='status != null and status != \"\"'>",
            " AND j.status = #{status}",
            "</if>",
            "<if test='jianzhifenlei != null and jianzhifenlei != \"\"'>",
            " AND j.jianzhifenlei = #{jianzhifenlei}",
            "</if>",
            "<if test='startDate != null and startDate != \"\"'>",
            " AND DATE(j.faburiqi) &gt;= #{startDate}",
            "</if>",
            "<if test='endDate != null and endDate != \"\"'>",
            " AND DATE(j.faburiqi) &lt;= #{endDate}",
            "</if>",
            "</script>"})
    Long countJobAudits(Map<String, Object> params);

    /**
     * 更新职位审核状态
     */
    @Update("UPDATE job SET status = #{status} WHERE id = #{id}")
    void updateJobAuditStatus(Map<String, Object> params);

    /**
     * 根据状态统计数量
     */
    @Select("SELECT COUNT(*) FROM job WHERE status = #{status}")
    Long countByStatus(@Param("status") String status);

    /**
     * 获取推荐职位
     */
    @Select("SELECT j.*, c.qiyemingcheng " +
            "FROM job j " +
            "LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' " +
            "ORDER BY j.faburiqi DESC " +
            "LIMIT 10")
    List<Job> getRecommendJobs(@Param("xuexiao") String xuexiao, @Param("xueli") String xueli);

    /**
     * 获取最新的活跃职位
     */
    @Select("SELECT j.*, c.qiyemingcheng " +
            "FROM job j " +
            "LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' " +
            "ORDER BY j.faburiqi DESC " +
            "LIMIT 10")
    List<Job> getLatestActiveJobs();

    /**
     * 根据ID查询职位
     * @param id 职位ID
     * @return 职位信息
     */
    @Select("SELECT * FROM job WHERE id = #{id}")
    Job selectById(@Param("id") Long id);

    /**
     * 根据分类获取职位
     * @param jianzhifenlei 兼职分类
     * @return 职位列表
     */
    @Select("SELECT j.*, c.qiyemingcheng " +
            "FROM job j " +
            "LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' AND j.jianzhifenlei = #{jianzhifenlei} " +
            "ORDER BY j.faburiqi DESC " +
            "LIMIT 20")
    List<Job> getJobsByCategory(@Param("jianzhifenlei") String jianzhifenlei);

    // 获取兼职列表（分页）
    @Select("SELECT j.*, c.qiyemingcheng as company " +
            "FROM job j LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' " +
            "ORDER BY j.faburiqi DESC, j.addtime DESC " +
            "LIMIT #{offset}, #{size}")
    List<Job> selectJobs(@Param("offset") int offset, @Param("size") int size);

    // 搜索兼职
    @Select("SELECT j.*, c.qiyemingcheng as company " +
            "FROM job j LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' AND (j.jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') OR c.qiyemingcheng LIKE CONCAT('%', #{keyword}, '%')) " +
            "ORDER BY j.faburiqi DESC, j.addtime DESC " +
            "LIMIT #{offset}, #{size}")
    List<Job> searchJobs(@Param("keyword") String keyword, @Param("offset") int offset, @Param("size") int size);

    // 获取兼职总数
    @Select("SELECT COUNT(*) FROM job WHERE status = 'active'")
    int countJobs();

    // 根据关键词获取兼职总数
    @Select("SELECT COUNT(*) FROM job j LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao " +
            "WHERE j.status = 'active' AND (j.jianzhimingcheng LIKE CONCAT('%', #{keyword}, '%') OR c.qiyemingcheng LIKE CONCAT('%', #{keyword}, '%'))")
    int countJobsByKeyword(@Param("keyword") String keyword);

    // 根据ID获取兼职
    @Select("SELECT j.*, c.qiyemingcheng as company FROM job j LEFT JOIN company c ON j.qiyezhanghao = c.qiyezhanghao WHERE j.id = #{id}")
    Job selectJobById(@Param("id") Long id);

    // 检查学生是否已申请该职位
    @Select("SELECT COUNT(*) FROM job_application WHERE jianzhimingcheng = #{jobTitle} AND xuehao = #{studentId}")
    int checkApplicationExists(@Param("jobTitle") String jobTitle, @Param("studentId") String studentId);

    // 插入申请记录
    @Insert("INSERT INTO job_application (id, jianzhimingcheng,jianzhifengmian, jianzhifenlei, qiyezhanghao, xuehao, toudiriqi, application_status) " +
            "VALUES (#{id}, #{jobTitle},#{jianzhifengmian}, #{jobCategory}, #{companyAccount}, #{studentId}, CURDATE(), 'pending')")
    int insertApplication(@Param("id") Long id,
                          @Param("jobTitle") String jobTitle,
                          @Param("jianzhifengmian") String jianzhifengmian,
                          @Param("jobCategory") String jobCategory,
                          @Param("companyAccount") String companyAccount,
                          @Param("studentId") String studentId);



    //----------------------
    /**
     * 分页查询招聘信息列表
     */
    @Select({"<script>",
            "SELECT * FROM job WHERE 1=1",
            "<if test='jianzhimingcheng != null and jianzhimingcheng != \"\"'>",
            " AND jianzhimingcheng LIKE CONCAT('%', #{jianzhimingcheng}, '%')",
            "</if>",
            "<if test='jianzhifenlei != null and jianzhifenlei != \"\"'>",
            " AND jianzhifenlei = #{jianzhifenlei}",
            "</if>",
            "<if test='status != null and status != \"\"'>",
            " AND status = #{status}",
            "</if>",
            " ORDER BY addtime DESC",
            " LIMIT #{offset}, #{pageSize}",
            "</script>"
    })
    List<Job> selectJobList(@Param("offset") int offset, @Param("pageSize") int pageSize,
                            @Param("jianzhimingcheng") String jianzhimingcheng,
                            @Param("jianzhifenlei") String jianzhifenlei,
                            @Param("status") String status);

    /**
     * 查询招聘信息总数
     */
    @Select({"<script>",
            "SELECT COUNT(*) FROM job WHERE 1=1",
            "<if test='jianzhimingcheng != null and jianzhimingcheng != \"\"'>",
            " AND jianzhimingcheng LIKE CONCAT('%', #{jianzhimingcheng}, '%')",
            "</if>",
            "<if test='jianzhifenlei != null and jianzhifenlei != \"\"'>",
            " AND jianzhifenlei = #{jianzhifenlei}",
            "</if>",
            "<if test='status != null and status != \"\"'>",
            " AND status = #{status}",
            "</if>",
            "</script>"
    })
    Long selectJobCount(@Param("jianzhimingcheng") String jianzhimingcheng,
                        @Param("jianzhifenlei") String jianzhifenlei,
                        @Param("status") String status);



    /**
     * 插入招聘信息 - 使用数据库自增ID
     */
    @Insert("INSERT INTO job (jianzhimingcheng, jianzhifengmian, jianzhifenlei, " +
            "xueliyaoqiu, zhaopinrenshu, zhize, jianzhidizhi, xinchoudaiyu, " +
            "zhiweiyaoqiu, qiyezhanghao, faburiqi, addtime, status) " +
            "VALUES (#{jianzhimingcheng}, #{jianzhifengmian}, #{jianzhifenlei}, " +
            "#{xueliyaoqiu}, #{zhaopinrenshu}, #{zhize}, #{jianzhidizhi}, #{xinchoudaiyu}, " +
            "#{zhiweiyaoqiu}, #{qiyezhanghao}, #{faburiqi}, #{addtime}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertJob(Job job);

    /**
     * 更新招聘信息
     */
    @Update("UPDATE job SET " +
            "jianzhimingcheng = #{jianzhimingcheng}, " +
            "jianzhifengmian = #{jianzhifengmian}, " +
            "jianzhifenlei = #{jianzhifenlei}, " +
            "xueliyaoqiu = #{xueliyaoqiu}, " +
            "zhaopinrenshu = #{zhaopinrenshu}, " +
            "zhize = #{zhize}, " +
            "jianzhidizhi = #{jianzhidizhi}, " +
            "xinchoudaiyu = #{xinchoudaiyu}, " +
            "zhiweiyaoqiu = #{zhiweiyaoqiu}, " +
            "faburiqi = #{faburiqi} " +
            "WHERE id = #{id}")
    void updateJob(Job job);

    /**
     * 根据企业账号查询招聘信息
     */
    @Select("SELECT * FROM job WHERE qiyezhanghao = #{qiyezhanghao} ORDER BY addtime DESC")
    List<Job> selectJobsByCompany(String qiyezhanghao);
}