package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.JobCategory;
import com.chaohu.campusparttime.mapper.CategoryMapper;
import com.chaohu.campusparttime.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 分类管理服务实现类
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;

    /**
     * 获取分类列表（分页）
     * @param request 分页请求参数
     * @return 分类列表
     */
    @Override
    public List<JobCategory> getCategories(PageRequest request) {
        try {
            int offset = (request.getPage() - 1) * request.getSize();
            return categoryMapper.selectCategories(request.getKeyword(), offset, request.getSize());
        } catch (Exception e) {
            log.error("获取分类列表失败", e);
            throw new RuntimeException("获取分类列表失败");
        }
    }

    /**
     * 创建分类
     * @param category 分类实体
     */
    @Override
    @Transactional
    public void createCategory(JobCategory category) {
        try {
            // 检查分类名称是否已存在
            List<JobCategory> existing = categoryMapper.selectCategories(category.getJianzhifenlei(), 0, 1);
            if (!existing.isEmpty()) {
                throw new RuntimeException("分类名称已存在");
            }

            int result = categoryMapper.insertCategory(category);
            if (result <= 0) {
                throw new RuntimeException("创建分类失败");
            }
            log.info("创建分类成功: {}", category.getJianzhifenlei());
        } catch (Exception e) {
            log.error("创建分类失败: {}", category.getJianzhifenlei(), e);
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * 更新分类
     * @param id 分类ID
     * @param category 分类实体
     */
    @Override
    @Transactional
    public void updateCategory(Long id, JobCategory category) {
        try {
            // 检查分类是否存在
            JobCategory existing = categoryMapper.selectById(id);
            if (existing == null) {
                throw new RuntimeException("分类不存在");
            }

            category.setId(id);
            int result = categoryMapper.updateCategory(category);
            if (result <= 0) {
                throw new RuntimeException("更新分类失败");
            }
            log.info("更新分类成功: ID={}", id);
        } catch (Exception e) {
            log.error("更新分类失败: ID={}", id, e);
            throw new RuntimeException(e.getMessage());
        }
    }

    /**
     * 删除分类
     * @param id 分类ID
     */
    @Override
    @Transactional
    public void deleteCategory(Long id) {
        try {
            // 检查分类是否存在
            JobCategory category = categoryMapper.selectById(id);
            if (category == null) {
                throw new RuntimeException("分类不存在");
            }

            // 检查是否有职位使用该分类
            int jobCount = categoryMapper.countJobsByCategory(category.getJianzhifenlei());
            if (jobCount > 0) {
                throw new RuntimeException("该分类下还有职位，无法删除");
            }

            int result = categoryMapper.deleteCategory(id);
            if (result <= 0) {
                throw new RuntimeException("删除分类失败");
            }
            log.info("删除分类成功: ID={}", id);
        } catch (Exception e) {
            log.error("删除分类失败: ID={}", id, e);
            throw new RuntimeException(e.getMessage());
        }
    }
}