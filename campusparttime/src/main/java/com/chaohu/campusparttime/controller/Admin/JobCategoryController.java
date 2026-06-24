package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.entity.JobCategory;
import com.chaohu.campusparttime.service.JobCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员兼职分类管理控制器
 */
@RestController
@RequestMapping("/api/admin/categories")
public class JobCategoryController {

    @Autowired
    private JobCategoryService jobCategoryService;

    /**
     * 获取所有分类列表
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getCategories() {
        Map<String, Object> result = new HashMap<>();
        try {
            List<JobCategory> categories = jobCategoryService.getAllCategoriesWithCount();
            result.put("code", 200);
            result.put("message", "success");
            result.put("data", categories);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "加载分类列表失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 创建新分类
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCategory(@RequestBody JobCategory category) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobCategoryService.createCategory(category);
            if (success) {
                result.put("code", 200);
                result.put("message", "分类创建成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "分类创建失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "创建分类失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 更新分类信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateCategory(@PathVariable Long id, @RequestBody JobCategory category) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobCategoryService.updateCategory(id, category);
            if (success) {
                result.put("code", 200);
                result.put("message", "分类更新成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "分类更新失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "更新分类失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 删除分类
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCategory(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = jobCategoryService.deleteCategory(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "分类删除成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "分类删除失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "删除分类失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }
}