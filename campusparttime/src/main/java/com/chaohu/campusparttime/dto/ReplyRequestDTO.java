package com.chaohu.campusparttime.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 回复请求DTO
 */
@Data
public class ReplyRequestDTO {
    /**
     * 回复内容
     */
    @NotBlank(message = "回复内容不能为空")
    @Size(min = 5, max = 500, message = "回复内容长度应在5-500个字符之间")
    private String content;

    /**
     * 管理员名称
     */
    @NotBlank(message = "回复人姓名不能为空")
    @Size(max = 20, message = "回复人姓名长度不能超过20个字符")
    private String adminName;
}