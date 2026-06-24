package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.JobCategory;

import java.util.List;

/**
 * 分类管理服务接口
 */
public interface CategoryService {
    List<JobCategory> getCategories(PageRequest request);
    void createCategory(JobCategory category);
    void updateCategory(Long id, JobCategory category);
    void deleteCategory(Long id);
}
