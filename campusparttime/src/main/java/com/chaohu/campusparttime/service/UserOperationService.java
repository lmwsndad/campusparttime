package com.chaohu.campusparttime.service;

/**
 * 用户操作服务
 */
public interface UserOperationService {

    /**
     * 检查用户是否已操作
     */
    boolean hasUserOperated(Long userId, String targetType, Long targetId, String operationType);

    /**
     * 记录用户操作
     */
    boolean recordUserOperation(Long userId, String userType, String targetType,
                                Long targetId, String operationType);

    /**
     * 取消用户操作
     */
    boolean cancelUserOperation(Long userId, String targetType, Long targetId, String operationType);
}