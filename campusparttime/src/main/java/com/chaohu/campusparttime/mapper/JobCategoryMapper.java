package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.JobCategory;
import org.apache.ibatis.annotations.*;

import java.util.List;
/**
 * 兼职分类Mapper接口
 */
@Mapper
public interface JobCategoryMapper {

    @Select("SELECT COUNT(*) FROM job_category WHERE jianzhifenlei = #{categoryName}")
    int countByCategoryName(@Param("categoryName") String categoryName);



        /**
         * 查询所有分类
         * @return 分类列表
         */
        @Select("SELECT * FROM job_category ORDER BY addtime DESC")
        List<JobCategory> findAll();

        /**
         * 根据ID查询分类
         * @param id 分类ID
         * @return 分类信息
         */
        @Select("SELECT * FROM job_category WHERE id = #{id}")
        JobCategory findById(Long id);

        /**
         * 插入新分类
         * @param category 分类信息
         * @return 影响行数
         */
        @Insert("INSERT INTO job_category (addtime, jianzhifenlei, image) " +
                "VALUES (#{addtime}, #{jianzhifenlei}, #{image})")
        @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
        int insert(JobCategory category);

        /**
         * 更新分类
         * @param category 分类信息
         * @return 影响行数
         */
        @Update("UPDATE job_category SET jianzhifenlei = #{jianzhifenlei}, image = #{image} WHERE id = #{id}")
        int update(JobCategory category);

        /**
         * 删除分类
         * @param id 分类ID
         * @return 影响行数
         */
        @Delete("DELETE FROM job_category WHERE id = #{id}")
        int delete(Long id);

        /**
         * 根据分类名称查询
         * @param jianzhifenlei 分类名称
         * @return 分类信息
         */
        @Select("SELECT * FROM job_category WHERE jianzhifenlei = #{jianzhifenlei}")
        JobCategory findByCategoryName(String jianzhifenlei);

        /**
         * 查询分类及其关联的职位数量
         * @return 分类列表包含职位数量
         */
        @Select("SELECT jc.*, COUNT(j.id) as job_count FROM job_category jc " +
                "LEFT JOIN job j ON jc.jianzhifenlei = j.jianzhifenlei " +
                "GROUP BY jc.id ORDER BY jc.addtime DESC")
        List<JobCategory> findCategoriesWithJobCount();
}