package com.chaohu.campusparttime.dto;// JobVO.java


import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * 职位信息VO
 */
@Data
public class JobVO {
    /**
     * 职位ID
     */
    private Long id;

    /**
     * 兼职名称
     */
    private String jianzhimingcheng;

    /**
     * 兼职封面
     */
    private String jianzhifengmian;

    /**
     * 兼职分类
     */
    private String jianzhifenlei;

    /**
     * 学历要求
     */
    private String xueliyaoqiu;

    /**
     * 招聘人数
     */
    private Integer zhaopinrenshu;

    /**
     * 职责
     */
    private String zhize;

    /**
     * 兼职地址
     */
    private String jianzhidizhi;

    /**
     * 薪酬待遇
     */
    private Double xinchoudaiyu;

    /**
     * 职位要求
     */
    private String zhiweiyaoqiu;

    /**
     * 企业账号
     */
    private String qiyezhanghao;

    /**
     * 企业名称
     */
    private String qiyemingcheng;

    /**
     * 发布日期
     */
    private LocalDate faburiqi;

    /**
     * 创建时间
     */
    private LocalDateTime addtime;

    /**
     * 状态：active-活跃, closed-已关闭
     */
    private String status;

    /**
     * 是否已申请（前端使用）
     */
    private Boolean applied;
}