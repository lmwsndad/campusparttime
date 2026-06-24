package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.entity.ForumPost;
import com.chaohu.campusparttime.mapper.ForumPostMapper;
import com.chaohu.campusparttime.service.ForumPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ForumPostServiceImpl implements ForumPostService {

    private final ForumPostMapper forumPostMapper;

    @Override
    public List<ForumPost> getForumPosts(Map<String, String> params) {
        String postType = params.get("postType");
        String keyword = params.get("keyword");
        String username = params.get("username");
        String istopStr = params.get("istop");
        String startDate = params.get("startDate");
        String endDate = params.get("endDate");

        Integer istop = null;
        if (istopStr != null && !istopStr.isEmpty()) {
            istop = Integer.parseInt(istopStr);
        }

        return forumPostMapper.findByConditions(postType, keyword, username, istop, startDate, endDate);
    }

    @Override
    public ForumPost getForumPostById(Long id) {
        return forumPostMapper.findById(id);
    }

    @Override
    public boolean updateTopStatus(Long id, Integer istop) {
        String toptime = istop == 1 ? LocalDateTime.now().toString() : null;
        return forumPostMapper.updateTopStatus(id, istop, toptime) > 0;
    }

    @Override
    public boolean updatePost(Long id, String title, String content) {
        return forumPostMapper.updatePost(id, title, content) > 0;
    }

    @Override
    @Transactional
    public boolean batchUpdateTopStatus(List<Long> ids, Integer istop) {
        return forumPostMapper.batchUpdateTopStatus(ids, istop) > 0;
    }

    @Override
    public boolean deletePost(Long id) {
        return forumPostMapper.deleteById(id) > 0;
    }

    @Override
    @Transactional
    public boolean batchDeletePosts(List<Long> ids) {
        return forumPostMapper.deleteBatchIds(ids) > 0;
    }

    @Override
    public Map<String, Integer> getForumStatistics() {
        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", forumPostMapper.getTotalCount());
        stats.put("topPosts", forumPostMapper.countTopPosts());
        stats.put("posts", forumPostMapper.countByPostType("post"));
        stats.put("replies", forumPostMapper.countByPostType("reply"));
        return stats;
    }

    @Override
    public boolean incrementViewCount(Long id) {
        return forumPostMapper.incrementViewCount(id) > 0;
    }
}