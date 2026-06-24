package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.entity.UserOperation;
import com.chaohu.campusparttime.mapper.UserOperationMapper;
import com.chaohu.campusparttime.service.UserOperationService;
import com.chaohu.campusparttime.util.IDGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserOperationServiceImpl implements UserOperationService {

    private final UserOperationMapper userOperationMapper;

    @Override
    public boolean hasUserOperated(Long userId, String targetType, Long targetId, String operationType) {
        int count = userOperationMapper.checkUserOperation(userId, targetType, targetId, operationType);
        return count > 0;
    }

    @Override
    @Transactional
    public boolean recordUserOperation(Long userId, String userType, String targetType,
                                       Long targetId, String operationType) {
        try {
            UserOperation operation = new UserOperation();
            operation.setId(IDGenerator.generateId());
            operation.setUserId(userId);
            operation.setUserType(userType);
            operation.setTargetType(targetType);
            operation.setTargetId(targetId);
            operation.setOperationType(operationType);
            operation.setOperationTime(LocalDateTime.now());

            return userOperationMapper.insert(operation) > 0;
        } catch (Exception e) {
            // 唯一约束冲突，说明已经操作过
            return false;
        }
    }

    @Override
    @Transactional
    public boolean cancelUserOperation(Long userId, String targetType, Long targetId, String operationType) {
        return userOperationMapper.deleteUserOperation(userId, targetType, targetId, operationType) > 0;
    }
}