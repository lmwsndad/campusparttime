package com.chaohu.campusparttime.dto;// DashboardStatsVO.java


import lombok.Data;

/**
 * 仪表板统计数据VO
 */
@Data
public class DashboardStatsVO {
    /**
     * 已申请职位数量
     */
    private Integer applicationCount;

    /**
     * 面试邀请数量
     */
    private Integer interviewCount;

    /**
     * 录取通知数量
     */
    private Integer offerCount;

    /**
     * 活跃职位数量
     */
    private Integer activeJobCount;
}