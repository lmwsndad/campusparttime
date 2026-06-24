package com.chaohu.campusparttime.dto.dashBoarddto;

import lombok.Data;

@Data
public class PositionDistribution {
    private String positionName;      // 岗位名称
    private Integer count;            // 投递数量
}
