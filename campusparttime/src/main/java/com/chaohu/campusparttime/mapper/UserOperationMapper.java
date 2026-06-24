package com.chaohu.campusparttime.mapper;

import com.chaohu.campusparttime.entity.UserOperation;
import org.apache.ibatis.annotations.*;

@Mapper
public interface UserOperationMapper {

    /**
     * 插入用户操作记录
     */
    @Insert("INSERT INTO user_operation (id, user_id, user_type, target_type, target_id, operation_type, operation_time) " +
            "VALUES (#{id}, #{userId}, #{userType}, #{targetType}, #{targetId}, #{operationType}, #{operationTime})")
    int insert(UserOperation userOperation);

    /**
     * 检查用户是否已操作
     */
    @Select("SELECT COUNT(*) FROM user_operation " +
            "WHERE user_id = #{userId} AND target_type = #{targetType} " +
            "AND target_id = #{targetId} AND operation_type = #{operationType}")
    int checkUserOperation(@Param("userId") Long userId,
                           @Param("targetType") String targetType,
                           @Param("targetId") Long targetId,
                           @Param("operationType") String operationType);

    /**
     * 删除用户操作记录
     */
    @Delete("DELETE FROM user_operation " +
            "WHERE user_id = #{userId} AND target_type = #{targetType} " +
            "AND target_id = #{targetId} AND operation_type = #{operationType}")
    int deleteUserOperation(@Param("userId") Long userId,
                            @Param("targetType") String targetType,
                            @Param("targetId") Long targetId,
                            @Param("operationType") String operationType);

    /**
     * 获取用户操作状态
     */
    @Select("SELECT * FROM user_operation " +
            "WHERE user_id = #{userId} AND target_type = #{targetType} " +
            "AND target_id = #{targetId} AND operation_type = #{operationType}")
    UserOperation getUserOperation(@Param("userId") Long userId,
                                   @Param("targetType") String targetType,
                                   @Param("targetId") Long targetId,
                                   @Param("operationType") String operationType);
}