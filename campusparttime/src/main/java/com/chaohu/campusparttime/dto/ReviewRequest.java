package com.chaohu.campusparttime.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
// 申请审核
@Data
public class ReviewRequest {
    @NotNull(message = "申请ID不能为空")
    private Long applicationId;

    @NotBlank(message = "状态不能为空")
    private String status; // approved, rejected

    private String feedback;
}
