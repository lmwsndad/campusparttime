package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.entity.JobCategory;
import com.chaohu.campusparttime.mapper.JobCategoryMapper;
import com.chaohu.campusparttime.service.JobCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 兼职分类服务实现类
 */
@Service
@Transactional
public class JobCategoryServiceImpl implements JobCategoryService {

    @Autowired
    private JobCategoryMapper jobCategoryMapper;

    @Override
    public List<JobCategory> getAllCategoriesWithCount() {
        return jobCategoryMapper.findCategoriesWithJobCount();
    }

    @Override
    public List<JobCategory> getAllCategories() {
        return jobCategoryMapper.findAll();
    }

    @Override
    public JobCategory getCategoryById(Long id) {
        return jobCategoryMapper.findById(id);
    }

    //创建分类
        @Override
        public boolean createCategory(JobCategory category) {
            // 检查分类名称是否已存在
            JobCategory existingCategory = jobCategoryMapper.findByCategoryName(category.getJianzhifenlei());
            if (existingCategory != null) {
                throw new RuntimeException("分类名称已存在");
            }
            category.setAddtime(LocalDateTime.now());
            int result = jobCategoryMapper.insert(category);
            return result > 0;
        }

    @Override
    public boolean updateCategory(Long id, JobCategory category) {
        // 检查分类名称是否与其他分类重复
        JobCategory existingCategory = jobCategoryMapper.findByCategoryName(category.getJianzhifenlei());
        if (existingCategory != null && !existingCategory.getId().equals(id)) {
            throw new RuntimeException("分类名称已存在");
        }

        category.setId(id);
        int result = jobCategoryMapper.update(category);
        return result > 0;
    }

    @Override
    public boolean deleteCategory(Long id) {
        JobCategory category = jobCategoryMapper.findById(id);
        if (category == null) {
            throw new RuntimeException("分类不存在");
        }

        // 检查是否有职位关联（这里需要JobMapper，可以注入）
        // 实际项目中应该检查关联关系

        int result = jobCategoryMapper.delete(id);
        return result > 0;
    }

    /**
     * 生成ID（示例方法，实际项目中可以使用雪花算法等）
     */
    private Long generateId() {
        return System.currentTimeMillis();
    }
}