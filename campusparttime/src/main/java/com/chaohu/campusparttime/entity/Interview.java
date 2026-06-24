package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@TableName("interview")
public class Interview {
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

    @TableField("qiyemingcheng")
    private String qiyemingcheng;

    @TableField("fuzeren")
    private String fuzeren;

    @TableField("mianshiriqi")
    private LocalDate mianshiriqi;

    @TableField("mianshishijian")
    private LocalTime mianshishijian;

    @TableField("leixing")
    private String leixing;

    @TableField("mianshididian")
    private String mianshididian;

    @TableField("xuehao")
    private String xuehao;

    @TableField("xingming")
    private String xingming;

    @TableField("mobile")
    private String mobile;

    @TableField("mianshibeizhu")
    private String mianshibeizhu;

    @TableField("caozuoriqi")
    private LocalDate caozuoriqi;

    @TableField("shhf")
    private String shhf;

    @TableField("interview_status")
    private String interviewStatus;

    @TableField("student_feedback")
    private String studentFeedback;

    @TableField("application_id")
    private Long applicationId;
}