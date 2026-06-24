package com.chaohu.campusparttime.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * 留言请求DTO
 */
@Data
public class MessageRequestDTO {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户名
     */
    private String username;

    /**
     * 留言内容
     */
    @NotBlank(message = "留言内容不能为空")
    @Size(min = 10, max = 500, message = "留言内容长度必须在10-500个字符之间")
    private String content;

    /**
     * 留言类型：suggestion-建议, question-问题, complaint-投诉
     */
    private String messageType = "suggestion";
}