package com.chaohu.campusparttime.dto.dashBoarddto;

import lombok.Data;

@Data
public class RecentApplication {
    private Long id;                  // 申请ID
    private String studentName;       // 学生姓名
    private String positionName;      // 应聘岗位
    private String applyTime;         // 投递时间
}
