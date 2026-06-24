package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.entity.ForumPost;
import java.util.List;
import java.util.Map;

public interface ForumPostService {

    List<ForumPost> getForumPosts(Map<String, String> params);

    ForumPost getForumPostById(Long id);

    boolean updateTopStatus(Long id, Integer istop);

    boolean updatePost(Long id, String title, String content);

    boolean batchUpdateTopStatus(List<Long> ids, Integer istop);

    boolean deletePost(Long id);

    boolean batchDeletePosts(List<Long> ids);

    Map<String, Integer> getForumStatistics();

    boolean incrementViewCount(Long id);
}