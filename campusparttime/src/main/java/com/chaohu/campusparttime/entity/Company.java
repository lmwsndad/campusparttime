package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("company")
public class Company {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("qiyezhanghao")
    private String qiyezhanghao;

    @TableField("mima")
    private String mima;

    @TableField("qiyemingcheng")
    private String qiyemingcheng;

    @TableField("qiyedizhi")
    private String qiyedizhi;

    @TableField("fuzeren")
    private String fuzeren;

    @TableField("qiyeyouxiang")
    private String qiyeyouxiang;

    @TableField("lianxishouji")
    private String lianxishouji;

    @TableField("yingyezhizhao")
    private String yingyezhizhao;

    @TableField("sfsh")
    private String sfsh;

    @TableField("shhf")
    private String shhf;
}