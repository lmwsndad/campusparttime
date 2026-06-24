package com.chaohu.campusparttime.dto.dashBoarddto;

import lombok.Data;

@Data
public class DashboardStats {
    private Integer recruitmentCount;  // 招聘岗位数
    private Integer applicationCount;  // 投递简历数
    private Integer interviewCount;    // 面试通知数
    private Integer admissionCount;    // 录取人数
    private Integer pendingReviewCount; // 待审核投递数
    private Integer pendingInterviewCount; // 待安排面试数
}