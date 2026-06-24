package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.entity.JobCategory;
import java.util.List;

public interface JobCategoryService {
    /**
     * 获取所有分类（包含职位数量）
     * @return 分类列表
     */
    List<JobCategory> getAllCategoriesWithCount();

    /**
     * 获取所有分类
     * @return 分类列表
     */
    List<JobCategory> getAllCategories();

    /**
     * 根据ID获取分类
     * @param id 分类ID
     * @return 分类信息
     */
    JobCategory getCategoryById(Long id);

    /**
     * 创建分类
     * @param category 分类信息
     * @return 是否成功
     */
    boolean createCategory(JobCategory category);

    /**
     * 更新分类
     * @param id 分类ID
     * @param category 分类信息
     * @return 是否成功
     */
    boolean updateCategory(Long id, JobCategory category);

    /**
     * 删除分类
     * @param id 分类ID
     * @return 是否成功
     */
    boolean deleteCategory(Long id);
}