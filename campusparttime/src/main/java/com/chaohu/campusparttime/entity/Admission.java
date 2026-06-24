package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@TableName("admission")
public class Admission {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("jianzhimingcheng")
    private String jianzhimingcheng;

    @TableField("jianzhifenlei")
    private String jianzhifenlei;

    @TableField("qiyezhanghao")
    private String qiyezhanghao;

    @TableField("qiyemingcheng")
    private String qiyemingcheng;

    @TableField("fuzeren")
    private String fuzeren;

    @TableField("kaigongriqi")
    private LocalDate kaigongriqi;

    @TableField("shangbandidian")
    private String shangbandidian;

    @TableField("xuehao")
    private String xuehao;

    @TableField("xingming")
    private String xingming;

    @TableField("mobile")
    private String mobile;

    @TableField("faburiqi")
    private LocalDate faburiqi;

    @TableField("admission_status")
    private String admissionStatus;

    @TableField("work_hours")
    private String workHours;

    @TableField("performance_rating")
    private Integer performanceRating;

    // 添加前端需要的额外字段（不在数据库表中）
    @TableField("work_content")
    private String workContent;           // 工作内容（前端需要）
    private String remark;                // 备注信息（前端需要）
    private String salary;                // 薪资待遇（前端需要）

    // 添加申请ID字段（用于前端传递）
    private String applicationId;
}