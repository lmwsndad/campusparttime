package com.chaohu.campusparttime.dto.dashBoarddto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ApplicationTrend {
    private LocalDate date;           // 日期
    private Integer count;            // 投递数量
}
