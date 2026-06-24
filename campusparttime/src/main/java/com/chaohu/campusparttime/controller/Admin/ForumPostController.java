package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.entity.ForumPost;
import com.chaohu.campusparttime.service.ForumPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/forum")
@RequiredArgsConstructor
public class ForumPostController {

    private final ForumPostService forumPostService;

    @GetMapping
    public ApiResponse<List<ForumPost>> getForumPosts(@RequestParam Map<String, String> params) {
        try {
            List<ForumPost> posts = forumPostService.getForumPosts(params);
            return ApiResponse.success(posts);
        } catch (Exception e) {
            return ApiResponse.error("获取论坛内容失败: " + e.getMessage());
        }
    }

    @GetMapping("/statistics")
    public ApiResponse<Map<String, Integer>> getForumStatistics() {
        try {
            Map<String, Integer> stats = forumPostService.getForumStatistics();
            return ApiResponse.success(stats);
        } catch (Exception e) {
            return ApiResponse.error("获取论坛统计失败: " + e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<ForumPost> getForumPostById(@PathVariable Long id) {
        try {
            ForumPost post = forumPostService.getForumPostById(id);
            if (post != null) {
                // 增加查看次数
                forumPostService.incrementViewCount(id);
            }
            return post != null ? ApiResponse.success(post) :
                    ApiResponse.error("帖子不存在");
        } catch (Exception e) {
            return ApiResponse.error("获取帖子详情失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}/top")
    public ApiResponse<Boolean> updateTopStatus(@PathVariable Long id, @RequestBody Map<String, Integer> topData) {
        try {
            Integer istop = topData.get("istop");
            boolean result = forumPostService.updateTopStatus(id, istop);
            return result ? ApiResponse.success("置顶状态更新成功", true) :
                    ApiResponse.error("置顶状态更新失败");
        } catch (Exception e) {
            return ApiResponse.error("置顶状态更新失败: " + e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Boolean> updatePost(@PathVariable Long id, @RequestBody ForumPost forumPost) {
        try {
            boolean result = forumPostService.updatePost(id, forumPost.getTitle(), forumPost.getContent());
            return result ? ApiResponse.success("帖子更新成功", true) :
                    ApiResponse.error("帖子更新失败");
        } catch (Exception e) {
            return ApiResponse.error("帖子更新失败: " + e.getMessage());
        }
    }

    @PostMapping("/batch-top")
    public ApiResponse<Boolean> batchUpdateTopStatus(@RequestBody Map<String, Object> batchData) {
        try {
            @SuppressWarnings("unchecked")
            List<Long> ids = (List<Long>) batchData.get("ids");
            Integer istop = (Integer) batchData.get("istop");

            if (ids == null || ids.isEmpty()) {
                return ApiResponse.error("请选择要操作的内容");
            }

            boolean result = forumPostService.batchUpdateTopStatus(ids, istop);
            return result ? ApiResponse.success("批量置顶操作成功", true) :
                    ApiResponse.error("批量置顶操作失败");
        } catch (Exception e) {
            return ApiResponse.error("批量置顶操作失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Boolean> deletePost(@PathVariable Long id) {
        try {
            boolean result = forumPostService.deletePost(id);
            return result ? ApiResponse.success("删除成功", true) :
                    ApiResponse.error("删除失败");
        } catch (Exception e) {
            return ApiResponse.error("删除失败: " + e.getMessage());
        }
    }

    @DeleteMapping("/batch")
    public ApiResponse<Boolean> batchDeletePosts(@RequestBody List<Long> ids) {
        try {
            if (ids == null || ids.isEmpty()) {
                return ApiResponse.error("请选择要删除的内容");
            }
            boolean result = forumPostService.batchDeletePosts(ids);
            return result ? ApiResponse.success("批量删除成功", true) :
                    ApiResponse.error("批量删除失败");
        } catch (Exception e) {
            return ApiResponse.error("批量删除失败: " + e.getMessage());
        }
    }
}