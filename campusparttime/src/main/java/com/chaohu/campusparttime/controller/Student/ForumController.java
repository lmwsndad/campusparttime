package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.ForumPost;
import com.chaohu.campusparttime.service.ForumService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/forum")
@RequiredArgsConstructor
public class ForumController {

    private final ForumService forumService;

    /**
     * 获取帖子列表
     */
    @GetMapping("/posts")
    public ApiResponse<?> getPosts(PageRequest pageRequest) {
        return forumService.getPosts(pageRequest);
    }

    /**
     * 获取帖子详情
     */
    @GetMapping("/posts/{id}")
    public ApiResponse<?> getPostDetail(@PathVariable Long id) {
        return forumService.getPostDetail(id);
    }

    /**
     * 发布帖子
     */
    @PostMapping("/posts")
    public ApiResponse<?> createPost(@RequestBody ForumPost post) {
        return forumService.createPost(post);
    }

    /**
     * 点赞帖子
     */
    @PostMapping("/posts/{id}/like")
    public ApiResponse<?> likePost(@PathVariable Long id) {
        return forumService.likePost(id);
    }

    /**
     * 回复帖子
     */
    @PostMapping("/posts/{id}/replies")
    public ApiResponse<?> replyPost(@PathVariable Long id, @RequestBody ForumPost reply) {
        return forumService.replyPost(id, reply);
    }
}