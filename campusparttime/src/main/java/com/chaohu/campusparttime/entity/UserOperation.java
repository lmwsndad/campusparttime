package com.chaohu.campusparttime.entity;

import lombok.Data;
import java.time.LocalDateTime;

/**
 * 用户操作记录实体
 */
@Data
public class UserOperation {
    private Long id;
    private Long userId;
    private String userType; // student, company, admin
    private String targetType; // news, post
    private Long targetId;
    private String operationType; // like, collect
    private LocalDateTime operationTime;
}