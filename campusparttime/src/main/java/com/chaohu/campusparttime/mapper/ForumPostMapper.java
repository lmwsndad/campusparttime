package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.ForumPost;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ForumPostMapper extends BaseMapper<ForumPost> {

    @Select("SELECT * FROM forum_post WHERE parentid = 0 ORDER BY istop DESC, addtime DESC")
    List<ForumPost> selectMainPosts();

    @Select("SELECT * FROM forum_post WHERE parentid = #{postId} ORDER BY addtime ASC")
    List<ForumPost> selectRepliesByPostId(@Param("postId") Long postId);

    @Select("SELECT * FROM forum_post WHERE userid = #{userId} ORDER BY addtime DESC")
    List<ForumPost> selectByUserId(@Param("userId") Long userId);


    @Update("UPDATE forum_post SET reply_count = reply_count + 1 WHERE id = #{id}")
    int incrementReplyCount(@Param("id") Long id);

    @Update("UPDATE forum_post SET like_count = like_count + 1 WHERE id = #{id}")
    int incrementLikeCount(@Param("id") Long id);

    @Select("SELECT COUNT(*) FROM forum_post WHERE parentid = #{postId}")
    int countRepliesByPostId(@Param("postId") Long postId);


    @Results({
            @Result(column = "view_count", property = "viewCount"),
            @Result(column = "reply_count", property = "replyCount"),
            @Result(column = "like_count", property = "likeCount"),
            @Result(column = "post_type", property = "postType")
    })
    @Select({"<script>",
            "SELECT * FROM forum_post WHERE 1=1",
            "<if test='postType != null and postType != \"\"'>",
            " AND post_type = #{postType}",
            "</if>",
            "<if test='keyword != null and keyword != \"\"'>",
            " AND (title LIKE CONCAT('%', #{keyword}, '%') OR content LIKE CONCAT('%', #{keyword}, '%'))",
            "</if>",
            "<if test='username != null and username != \"\"'>",
            " AND username LIKE CONCAT('%', #{username}, '%')",
            "</if>",
            "<if test='istop != null'>",
            " AND istop = #{istop}",
            "</if>",
            "<if test='startDate != null and endDate != null'>",
            " AND DATE(addtime) BETWEEN #{startDate} AND #{endDate}",
            "</if>",
            " ORDER BY istop DESC, addtime DESC",
            "</script>"})
    List<ForumPost> findByConditions(@Param("postType") String postType,
                                     @Param("keyword") String keyword,
                                     @Param("username") String username,
                                     @Param("istop") Integer istop,
                                     @Param("startDate") String startDate,
                                     @Param("endDate") String endDate);

    @Select("SELECT * FROM forum_post WHERE id = #{id}")
    ForumPost findById(@Param("id") Long id);

    @Update("UPDATE forum_post SET istop = #{istop}, toptime = #{toptime} WHERE id = #{id}")
    int updateTopStatus(@Param("id") Long id, @Param("istop") Integer istop, @Param("toptime") String toptime);

    @Update("UPDATE forum_post SET title = #{title}, content = #{content} WHERE id = #{id}")
    int updatePost(@Param("id") Long id, @Param("title") String title, @Param("content") String content);

    @Update({"<script>",
            "UPDATE forum_post SET istop = #{istop} WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>",
            "#{id}",
            "</foreach>",
            "</script>"})
    int batchUpdateTopStatus(@Param("ids") List<Long> ids, @Param("istop") Integer istop);

    @Delete("DELETE FROM forum_post WHERE id = #{id}")
    int deleteById(@Param("id") Long id);

    @Delete({"<script>",
            "DELETE FROM forum_post WHERE id IN",
            "<foreach collection='ids' item='id' open='(' separator=',' close=')'>",
            "#{id}",
            "</foreach>",
            "</script>"})
    int deleteBatchIds(@Param("ids") List<Long> ids);

    @Select("SELECT COUNT(*) FROM forum_post WHERE istop = 1")
    int countTopPosts();

    @Select("SELECT COUNT(*) FROM forum_post WHERE post_type = #{postType}")
    int countByPostType(@Param("postType") String postType);

    @Select("SELECT COUNT(*) FROM forum_post")
    int getTotalCount();

    @Update("UPDATE forum_post SET view_count = view_count + 1 WHERE id = #{id}")
    int incrementViewCount(@Param("id") Long id);
}