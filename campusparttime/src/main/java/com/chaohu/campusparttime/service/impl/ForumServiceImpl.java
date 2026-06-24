package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.PageRequest;
import com.chaohu.campusparttime.entity.ForumPost;
import com.chaohu.campusparttime.mapper.ForumMapper;
import com.chaohu.campusparttime.mapper.ForumPostMapper;
import com.chaohu.campusparttime.service.ForumService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ForumServiceImpl implements ForumService {

    private final ForumMapper forumMapper;

    @Override
    public ApiResponse<?> getPosts(PageRequest pageRequest) {
        try {
            int offset = (pageRequest.getPage() - 1) * pageRequest.getSize();
            List<ForumPost> posts;
            int total;

            if (pageRequest.getKeyword() != null && !pageRequest.getKeyword().trim().isEmpty()) {
                // 搜索帖子
                posts = forumMapper.searchPosts(pageRequest.getKeyword().trim(), offset, pageRequest.getSize());
                total = forumMapper.countPostsByKeyword(pageRequest.getKeyword().trim());
            } else {
                // 获取所有帖子
                posts = forumMapper.selectPosts(offset, pageRequest.getSize());
                total = forumMapper.countPosts();
            }

            Map<String, Object> result = new HashMap<>();
            result.put("list", posts);
            result.put("total", total);
            result.put("page", pageRequest.getPage());
            result.put("size", pageRequest.getSize());

            return ApiResponse.success(result);
        } catch (Exception e) {
            log.error("获取帖子列表失败", e);
            return ApiResponse.error("获取帖子列表失败: " + e.getMessage());
        }
    }

    @Override
    public ApiResponse<?> getPostDetail(Long postId) {
        try {
            ForumPost post = forumMapper.selectPostById(postId);
            if (post == null) {
                return ApiResponse.error("帖子不存在");
            }

            // 获取帖子的回复
            List<ForumPost> replies = forumMapper.selectRepliesByPostId(postId);
            post.setReplies(replies);

            return ApiResponse.success(post);
        } catch (Exception e) {
            log.error("获取帖子详情失败, postId: {}", postId, e);
            return ApiResponse.error("获取帖子详情失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> createPost(ForumPost post) {
        try {
            log.info("开始发布帖子, 标题: {}, 内容长度: {}", post.getTitle(), post.getContent() != null ? post.getContent().length() : 0);

            // 验证必填字段
            if (post.getTitle() == null || post.getTitle().trim().isEmpty()) {
                return ApiResponse.error("帖子标题不能为空");
            }
            if (post.getContent() == null || post.getContent().trim().isEmpty()) {
                return ApiResponse.error("帖子内容不能为空");
            }
            if (post.getUsername() == null || post.getUsername().trim().isEmpty()) {
                return ApiResponse.error("用户名不能为空");
            }

            // 设置帖子基本信息
            post.setId(System.currentTimeMillis());
            post.setAddtime(LocalDateTime.now());
            post.setParentid(0L); // 0表示主帖
            post.setViewCount(0);
            post.setReplyCount(0);
            post.setLikeCount(0);
            post.setIstop(0);

            if (post.getPostType() == null) {
                post.setPostType("normal");
            }

            // 确保 avatarurl 不为 null
            if (post.getAvatarurl() == null) {
                post.setAvatarurl("");
            }

            log.info("插入帖子数据: ID={}, 标题={}, 用户={}", post.getId(), post.getTitle(), post.getUsername());

            int result = forumMapper.insertPost(post);
            if (result > 0) {
                log.info("帖子发布成功, ID: {}", post.getId());
                return ApiResponse.success("发布成功");
            } else {
                log.error("帖子插入失败，影响行数: 0");
                return ApiResponse.error("发布失败");
            }
        } catch (Exception e) {
            log.error("发布帖子失败", e);
            return ApiResponse.error("发布失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> likePost(Long postId) {
        try {
            int result = forumMapper.incrementLikeCount(postId);
            if (result > 0) {
                return ApiResponse.success("点赞成功");
            } else {
                return ApiResponse.error("点赞失败，帖子可能不存在");
            }
        } catch (Exception e) {
            log.error("点赞帖子失败, postId: {}", postId, e);
            return ApiResponse.error("点赞失败: " + e.getMessage());
        }
    }

    @Override
    @Transactional
    public ApiResponse<?> replyPost(Long postId, ForumPost reply) {
        try {
            // 检查主帖是否存在
            ForumPost mainPost = forumMapper.selectPostById(postId);
            if (mainPost == null) {
                return ApiResponse.error("帖子不存在");
            }

            // 验证必填字段
            if (reply.getContent() == null || reply.getContent().trim().isEmpty()) {
                return ApiResponse.error("回复内容不能为空");
            }
            if (reply.getUsername() == null || reply.getUsername().trim().isEmpty()) {
                return ApiResponse.error("用户名不能为空");
            }

            // 设置回复信息
            reply.setId(System.currentTimeMillis());
            reply.setAddtime(LocalDateTime.now());
            reply.setParentid(postId);
            reply.setViewCount(0);
            reply.setReplyCount(0);
            reply.setLikeCount(0);
            reply.setIstop(0);
            reply.setPostType("normal");

            // 为回复设置标题
            String mainPostTitle = mainPost.getTitle();
            if (mainPostTitle.length() > 20) {
                mainPostTitle = mainPostTitle.substring(0, 20) + "...";
            }
            reply.setTitle("回复: " + mainPostTitle);

            // 确保 avatarurl 不为 null
            if (reply.getAvatarurl() == null) {
                reply.setAvatarurl("");
            }

            int result = forumMapper.insertPost(reply);
            if (result > 0) {
                // 更新主帖的回复数
                forumMapper.incrementReplyCount(postId);
                return ApiResponse.success("回复成功");
            } else {
                return ApiResponse.error("回复失败");
            }
        } catch (Exception e) {
            log.error("回复帖子失败, postId: {}", postId, e);
            return ApiResponse.error("回复失败: " + e.getMessage());
        }
    }
}