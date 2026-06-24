package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.ForumPost;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ForumMapper {
    // 获取帖子列表（分页）
    @Select("SELECT * FROM forum_post WHERE parentid = 0 ORDER BY istop DESC, toptime DESC, addtime DESC LIMIT #{offset}, #{size}")
    List<ForumPost> selectPosts(@Param("offset") int offset, @Param("size") int size);

    // 根据关键词搜索帖子
    @Select("SELECT * FROM forum_post WHERE parentid = 0 AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%')) ORDER BY addtime DESC LIMIT #{offset}, #{size}")
    List<ForumPost> searchPosts(@Param("keyword") String keyword, @Param("offset") int offset, @Param("size") int size);

    // 获取帖子总数
    @Select("SELECT COUNT(*) FROM forum_post WHERE parentid = 0")
    int countPosts();

    // 根据关键词获取帖子总数
    @Select("SELECT COUNT(*) FROM forum_post WHERE parentid = 0 AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%'))")
    int countPostsByKeyword(@Param("keyword") String keyword);

    // 根据ID获取帖子
    @Select("SELECT * FROM forum_post WHERE id = #{id}")
    ForumPost selectPostById(@Param("id") Long id);

    // 获取帖子的回复
    @Select("SELECT * FROM forum_post WHERE parentid = #{postId} ORDER BY addtime ASC")
    List<ForumPost> selectRepliesByPostId(@Param("postId") Long postId);

    // 插入新帖子
    @Insert("INSERT INTO forum_post (id, title, content, parentid, userid, username, avatarurl, post_type) " +
            "VALUES (#{id}, #{title}, #{content}, #{parentid}, #{userid}, #{username}, #{avatarurl}, #{postType})")
    int insertPost(ForumPost post);

    // 更新帖子点赞数
    @Update("UPDATE forum_post SET like_count = like_count + 1 WHERE id = #{id}")
    int incrementLikeCount(@Param("id") Long id);

    // 更新帖子回复数
    @Update("UPDATE forum_post SET reply_count = reply_count + 1 WHERE id = #{id}")
    int incrementReplyCount(@Param("id") Long id);
}
