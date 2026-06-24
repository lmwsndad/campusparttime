package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("student")
public class Student {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("xuehao")
    private String xuehao;

    @TableField("mima")
    private String mima;

    @TableField("xingming")
    private String xingming;

    @TableField("xingbie")
    private String xingbie;

    @TableField("xueli")
    private String xueli;

    @TableField("xuexiao")
    private String xuexiao;

    @TableField("touxiang")
    private String touxiang;

    @TableField("mobile")
    private String mobile;
}