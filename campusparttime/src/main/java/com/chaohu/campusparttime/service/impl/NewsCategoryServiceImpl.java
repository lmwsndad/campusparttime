package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.service.NewsCategoryService;
import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.NewsCategory;
import com.chaohu.campusparttime.mapper.NewsCategoryMapper;
import com.chaohu.campusparttime.util.IDGenerator;
import com.chaohu.campusparttime.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NewsCategoryServiceImpl implements NewsCategoryService {

    private final NewsCategoryMapper newsCategoryMapper;

    @Override
    public ApiResponse<List<NewsCategory>> getAllCategories() {
        List<NewsCategory> categories = newsCategoryMapper.selectList(null);
        return ApiResponse.success(categories);
    }

    @Override
    public ApiResponse<?> addCategory(NewsCategory category) {
        int count = newsCategoryMapper.countByTypeName(category.getTypename());
        if (count > 0) {
            throw BusinessException.of("分类名称已存在");
        }

        category.setId(IDGenerator.generateId());
        int result = newsCategoryMapper.insert(category);
        if (result > 0) {
            return ApiResponse.success("资讯分类添加成功");
        } else {
            throw BusinessException.OPERATION_FAILED;
        }
    }

    @Override
    public ApiResponse<?> updateCategory(Long id, NewsCategory category) {
        NewsCategory existing = newsCategoryMapper.selectById(id);
        if (existing == null) {
            throw BusinessException.DATA_NOT_FOUND;
        }

        if (!existing.getTypename().equals(category.getTypename())) {
            int count = newsCategoryMapper.countByTypeName(category.getTypename());
            if (count > 0) {
                throw BusinessException.of("分类名称已存在");
            }
        }

        category.setId(id);
        int result = newsCategoryMapper.updateById(category);
        if (result > 0) {
            return ApiResponse.success("资讯分类更新成功");
        } else {
            throw BusinessException.OPERATION_FAILED;
        }
    }

    @Override
    public ApiResponse<?> deleteCategory(Long id) {
        NewsCategory category = newsCategoryMapper.selectById(id);
        if (category == null) {
            throw BusinessException.DATA_NOT_FOUND;
        }

        int result = newsCategoryMapper.deleteById(id);
        if (result > 0) {
            return ApiResponse.success("资讯分类删除成功");
        } else {
            throw BusinessException.OPERATION_FAILED;
        }
    }
}