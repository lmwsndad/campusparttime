package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("news")
public class News {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("title")
    private String title;

    @TableField("introduction")
    private String introduction;

    @TableField("typename")
    private String typename;

    @TableField("name")
    private String name;

    @TableField("headportrait")
    private String headportrait;

    @TableField("clicknum")
    private Integer clicknum;

    @TableField("clicktime")
    private LocalDateTime clicktime;

    @TableField("thumbsupnum")
    private Integer thumbsupnum;

    @TableField("crazilynum")
    private Integer crazilynum;

    @TableField("storeupnum")
    private Integer storeupnum;

    @TableField("picture")
    private String picture;

    @TableField("content")
    private String content;

    @TableField("news_status")
    private String newsStatus;

    // 添加用户操作状态字段（不映射到数据库）
    private Boolean liked = false;
    private Boolean collected = false;
}