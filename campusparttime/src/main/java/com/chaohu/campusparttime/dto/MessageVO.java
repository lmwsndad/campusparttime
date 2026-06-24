package com.chaohu.campusparttime.dto;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 留言响应VO
 */
@Data
public class MessageVO {
    /**
     * 留言ID
     */
    private Long id;

    /**
     * 用户ID
     */
    private Long userid;

    /**
     * 用户名
     */
    private String username;

    /**
     * 用户头像
     */
    private String avatar;

    /**
     * 用户类型：student-学生, company-企业
     */
    private String userType;

    /**
     * 留言内容
     */
    private String content;

    /**
     * 留言时间
     */
    private LocalDateTime createTime;

    /**
     * 是否已回复
     */
    private Boolean replied;

    /**
     * 留言类型：suggestion-建议, question-问题, complaint-投诉
     */
    private String messageType;

    /**
     * 状态：pending-待回复, replied-已回复
     */
    private String status;

    /**
     * 原始回复内容（数据库字段）
     */
    private String reply;

    /**
     * 回复时间
     */
    private LocalDateTime replyTime;

    /**
     * 回复信息（解析后的结构化数据）
     */
    private ReplyInfo replyInfo;

    @Data
    public static class ReplyInfo {
        /**
         * 回复内容
         */
        private String content;

        /**
         * 回复管理员名称
         */
        private String adminName;

        /**
         * 回复时间
         */
        private LocalDateTime createTime;
    }
}