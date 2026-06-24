package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.entity.News;
import com.chaohu.campusparttime.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping
    public ApiResponse<PageResult<News>> getNewsList(
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(required = false) String typename) {

        PageResult<News> result = newsService.getNewsByPage(page, size, typename);
        return ApiResponse.success(result);
    }

    @GetMapping("/{id}")
    public ApiResponse<News> getNewsDetail(@PathVariable Long id) {
        News news = newsService.getNewsById(id);
        if (news != null) {
            newsService.incrementClickCount(id);
            return ApiResponse.success(news);
        } else {
            return ApiResponse.error(404, "资讯不存在");
        }
    }

    @PostMapping("/{id}/like")
    public ApiResponse<?> likeNews(@PathVariable Long id) {
        boolean success = newsService.incrementThumbsUp(id);
        if (success) {
            // 重新获取资讯以更新状态
            News news = newsService.getNewsById(id);
            return ApiResponse.success("操作成功", news);
        } else {
            return ApiResponse.error("操作失败");
        }
    }

    @PostMapping("/{id}/collect")
    public ApiResponse<?> collectNews(@PathVariable Long id) {
        boolean success = newsService.incrementStoreUp(id);
        if (success) {
            // 重新获取资讯以更新状态
            News news = newsService.getNewsById(id);
            return ApiResponse.success("操作成功", news);
        } else {
            return ApiResponse.error("操作失败");
        }
    }

    @GetMapping("/categories")
    public ApiResponse<Map<String, Object>> getNewsCategories() {
        Map<String, Object> categories = newsService.getNewsCategories();
        return ApiResponse.success(categories);
    }
}