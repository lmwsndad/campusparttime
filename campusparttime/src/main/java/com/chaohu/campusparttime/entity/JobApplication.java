package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@TableName("job_application")
public class JobApplication {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("jianzhimingcheng")
    private String jianzhimingcheng;

    @TableField("jianzhifengmian")
    private String jianzhifengmian;

    @TableField("jianzhifenlei")
    private String jianzhifenlei;

    @TableField("qiyezhanghao")
    private String qiyezhanghao;

    @TableField("xuehao")
    private String xuehao;

    @TableField("jianlifujian")
    private String jianlifujian;

    @TableField("toudibeizhu")
    private String toudibeizhu;

    @TableField("toudiriqi")
    private LocalDate toudiriqi;

    @TableField("sfsh")
    private String sfsh;

    @TableField("shhf")
    private String shhf;

    @TableField("application_status")
    private String applicationStatus;

    // 关联字段
    private String xingming;
    private String xingbie;
    private String xueli;
    private String xuexiao;
    private String mobile;
}