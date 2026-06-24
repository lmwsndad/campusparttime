package com.chaohu.campusparttime.dto.dashBoarddto;

import lombok.Data;

@Data
public class PendingTask {
    private String type;              // 类型：投递、面试
    private Integer count;            // 数量
    private String description;       // 描述
}
