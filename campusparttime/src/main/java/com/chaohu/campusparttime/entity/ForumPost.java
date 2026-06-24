package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("forum_post")
public class ForumPost {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("title")
    private String title;

    @TableField("content")
    private String content;

    @TableField("parentid")
    private Long parentid;

    @TableField("userid")
    private Long userid;

    @TableField("username")
    private String username;

    @TableField("avatarurl")
    private String avatarurl;

    @TableField("istop")
    private Integer istop;

    @TableField("toptime")
    private LocalDateTime toptime;

    @TableField("view_count")
    private Integer viewCount;

    @TableField("reply_count")
    private Integer replyCount;

    @TableField("like_count")
    private Integer likeCount;

    @TableField("post_type")
    private String postType;

    // 关联的回复列表
    private List<ForumPost> replies;
}