package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("message_board")
public class MessageBoard {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("userid")
    private Long userid;

    @TableField("username")
    private String username;

    @TableField("content")
    private String content;

    @TableField("reply")
    private String reply;

    @TableField("reply_time")
    private LocalDateTime replyTime;

    @TableField("message_type")
    private String messageType;

    @TableField("status")
    private String status;
}