package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.JobCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 职位分类Mapper接口
 */
@Mapper
public interface CategoryMapper {

    /**
     * 查询分类列表（分页）
     */
    @Select("<script>" +
            "SELECT * FROM job_category WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            " AND jianzhifenlei LIKE CONCAT('%', #{keyword}, '%')" +
            "</if>" +
            " ORDER BY addtime DESC LIMIT #{size} OFFSET #{offset}" +
            "</script>")
    List<JobCategory> selectCategories(@Param("keyword") String keyword,
                                       @Param("offset") int offset,
                                       @Param("size") int size);

    /**
     * 统计分类数量
     */
    @Select("<script>" +
            "SELECT COUNT(*) FROM job_category WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            " AND jianzhifenlei LIKE CONCAT('%', #{keyword}, '%')" +
            "</if>" +
            "</script>")
    int countCategories(@Param("keyword") String keyword);

    /**
     * 新增分类
     */
    @Insert("INSERT INTO job_category (jianzhifenlei, image, addtime) " +
            "VALUES (#{jianzhifenlei}, #{image}, NOW())")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertCategory(JobCategory category);

    /**
     * 更新分类
     */
    @Update("UPDATE job_category SET jianzhifenlei = #{jianzhifenlei}, image = #{image} WHERE id = #{id}")
    int updateCategory(JobCategory category);

    /**
     * 删除分类
     */
    @Delete("DELETE FROM job_category WHERE id = #{id}")
    int deleteCategory(Long id);

    /**
     * 根据分类名称统计职位数量
     */
    @Select("SELECT COUNT(*) FROM job WHERE jianzhifenlei = #{categoryName}")
    int countJobsByCategory(@Param("categoryName") String categoryName);

    /**
     * 根据ID查询分类
     */
    @Select("SELECT * FROM job_category WHERE id = #{id}")
    JobCategory selectById(Long id);
}