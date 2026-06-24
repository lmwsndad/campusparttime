package com.chaohu.campusparttime.dto;

import lombok.Data;

/**
 * 留言统计DTO
 */
@Data
public class MessageStatsDTO {
    /**
     * 总留言数
     */
    private Long totalCount;

    /**
     * 待回复数
     */
    private Long pendingCount;

    /**
     * 已回复数
     */
    private Long repliedCount;
}