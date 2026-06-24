package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.entity.News;
import com.chaohu.campusparttime.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员招聘资讯管理控制器
 */
@RestController
@RequestMapping("/api/admin/news")
public class AdminNewsController {

    @Autowired
    private NewsService newsService;

    /**
     * 分页查询招聘资讯
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getNews(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String[] publishDate,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {

        Map<String, Object> result = new HashMap<>();
        try {
            String startDate = null;
            String endDate = null;

            if (publishDate != null && publishDate.length == 2) {
                startDate = publishDate[0];
                endDate = publishDate[1];
            }

            List<News> newsList = newsService.getNewsByCondition(category, status, startDate, endDate);

            // 手动分页逻辑
            int total = newsList.size();
            int fromIndex = (page - 1) * size;
            int toIndex = Math.min(fromIndex + size, total);
            List<News> pagedNews = newsList;
            if (fromIndex < total) {
                pagedNews = newsList.subList(fromIndex, toIndex);
            } else {
                pagedNews = java.util.Collections.emptyList();
            }

            result.put("code", 200);
            result.put("message", "success");

            Map<String, Object> data = new HashMap<>();
            data.put("list", pagedNews);
            data.put("total", total);
            result.put("data", data);

            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "加载资讯列表失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 创建招聘资讯
     */
    @PostMapping
    public ResponseEntity<Map<String, Object>> createNews(@RequestBody News news) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 基础校验
            if (news.getTitle() == null || news.getTitle().trim().isEmpty()) {
                result.put("code", 400);
                result.put("message", "资讯标题不能为空");
                return ResponseEntity.badRequest().body(result);
            }
            if (news.getContent() == null || news.getContent().trim().isEmpty()) {
                result.put("code", 400);
                result.put("message", "资讯内容不能为空");
                return ResponseEntity.badRequest().body(result);
            }

            boolean success = newsService.createNews(news);
            if (success) {
                result.put("code", 200);
                result.put("message", "资讯创建成功");
                result.put("data", news);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "资讯创建失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "资讯创建失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 更新招聘资讯
     */
    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateNews(@PathVariable Long id, @RequestBody News news) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 基础校验
            if (id == null || id <= 0) {
                result.put("code", 400);
                result.put("message", "资讯ID不能为空且必须大于0");
                return ResponseEntity.badRequest().body(result);
            }
            if (news.getTitle() != null && news.getTitle().trim().isEmpty()) {
                result.put("code", 400);
                result.put("message", "资讯标题不能为空");
                return ResponseEntity.badRequest().body(result);
            }

            boolean success = newsService.updateNews(id, news);
            if (success) {
                result.put("code", 200);
                result.put("message", "资讯更新成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "资讯更新失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "资讯更新失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 切换资讯状态
     */
    @PutMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> toggleNewsStatus(@PathVariable Long id, @RequestBody Map<String, String> params) {
        Map<String, Object> result = new HashMap<>();
        try {
            String status = params.get("status");
            if (status == null) {
                result.put("code", 400);
                result.put("message", "状态不能为空");
                return ResponseEntity.badRequest().body(result);
            }

            // 验证状态值
            if (!isValidStatus(status)) {
                result.put("code", 400);
                result.put("message", "无效的状态值");
                return ResponseEntity.badRequest().body(result);
            }

            boolean success = newsService.updateNewsStatus(id, status);
            if (success) {
                result.put("code", 200);
                result.put("message", "状态更新成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "状态更新失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "状态更新失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 删除招聘资讯
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteNews(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            boolean success = newsService.deleteNews(id);
            if (success) {
                result.put("code", 200);
                result.put("message", "资讯删除成功");
                result.put("data", true);
                return ResponseEntity.ok(result);
            } else {
                result.put("code", 500);
                result.put("message", "资讯删除失败");
                return ResponseEntity.status(500).body(result);
            }
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "资讯删除失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 获取资讯详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getNewsDetail(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            News news = newsService.getNewsById(id);
            if (news == null) {
                result.put("code", 404);
                result.put("message", "资讯不存在");
                return ResponseEntity.status(404).body(result);
            }

            result.put("code", 200);
            result.put("message", "success");
            result.put("data", news);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取资讯详情失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 获取资讯分类（可选接口）
     */
    @GetMapping("/categories")
    public ResponseEntity<Map<String, Object>> getNewsCategories() {
        Map<String, Object> result = new HashMap<>();
        try {
            // 这里可以返回固定的分类列表，或者从数据库动态获取
            List<String> categories = java.util.Arrays.asList(
                    "行业动态", "招聘信息", "政策解读", "求职技巧", "企业资讯", "校园招聘"
            );

            result.put("code", 200);
            result.put("message", "success");
            result.put("data", categories);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            result.put("code", 500);
            result.put("message", "获取分类失败：" + e.getMessage());
            return ResponseEntity.status(500).body(result);
        }
    }

    /**
     * 验证状态值是否有效
     */
    private boolean isValidStatus(String status) {
        return "published".equals(status) ||
                "draft".equals(status) ||
                "pending".equals(status) ||
                "rejected".equals(status);
    }
}