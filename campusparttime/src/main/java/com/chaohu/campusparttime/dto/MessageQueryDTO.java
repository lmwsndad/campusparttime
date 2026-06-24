package com.chaohu.campusparttime.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 留言查询DTO
 */
@Data
public class MessageQueryDTO extends PageRequest {
    /**
     * 回复状态：pending-待回复, replied-已回复
     */
    private String replyStatus;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 日期范围数组 [开始日期, 结束日期]
     */
    private String[] dateRange;

    /**
     * 关键词（搜索留言内容、用户名）
     */
    private String keyword;

    /**
     * 用户类型：student-学生, company-企业
     */
    private String userType;

    /**
     * 留言类型：suggestion-建议, question-问题, complaint-投诉
     */
    private String messageType;

    /**
     * 分页偏移量
     */
    private Integer offset;
}