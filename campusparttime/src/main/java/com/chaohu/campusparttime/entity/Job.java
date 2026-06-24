package com.chaohu.campusparttime.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Data
@TableName("job")
public class Job {
    @TableId(type = IdType.ASSIGN_ID)
    private Long id;

    @TableField("jianzhimingcheng")
    private String jianzhimingcheng;

    @TableField("jianzhifengmian")
    private String jianzhifengmian;

    @TableField("jianzhifenlei")
    private String jianzhifenlei;

    @TableField("xueliyaoqiu")
    private String xueliyaoqiu;

    @TableField("zhaopinrenshu")
    private Integer zhaopinrenshu;

    @TableField("zhize")
    private String zhize;

    @TableField("jianzhidizhi")
    private String jianzhidizhi;

    @TableField("xinchoudaiyu")
    private Double xinchoudaiyu;

    @TableField("zhiweiyaoqiu")
    private String zhiweiyaoqiu;

    @TableField("qiyezhanghao")
    private String qiyezhanghao;

    @TableField(exist = false)
    private String qiyemingcheng;

    @TableField("faburiqi")
    private LocalDate faburiqi;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("status")
    private String status;


    // 前端需要的字段
    private Boolean applied;
    private String company;
    private String location;
    private String salary;
    private String type;
    private String publishTime;
}