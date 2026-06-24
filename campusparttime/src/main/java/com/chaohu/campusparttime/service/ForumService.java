package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.ForumPost;
import org.springframework.stereotype.Service;

@Service
public interface ForumService {

    /**
     * 获取帖子列表
     */
    ApiResponse<?> getPosts(PageRequest pageRequest);

    /**
     * 获取帖子详情
     */
    ApiResponse<?> getPostDetail(Long postId);

    /**
     * 发布帖子
     */
    ApiResponse<?> createPost(ForumPost post);

    /**
     * 点赞帖子
     */
    ApiResponse<?> likePost(Long postId);

    /**
     * 回复帖子
     */
    ApiResponse<?> replyPost(Long postId, ForumPost reply);
}