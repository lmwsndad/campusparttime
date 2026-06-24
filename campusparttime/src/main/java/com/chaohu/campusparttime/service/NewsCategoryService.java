package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.NewsCategory;
import java.util.List;

public interface NewsCategoryService {
    ApiResponse<List<NewsCategory>> getAllCategories();
    ApiResponse<?> addCategory(NewsCategory category);
    ApiResponse<?> updateCategory(Long id, NewsCategory category);
    ApiResponse<?> deleteCategory(Long id);
}