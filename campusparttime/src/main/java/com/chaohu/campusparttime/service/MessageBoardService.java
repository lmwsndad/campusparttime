package com.chaohu.campusparttime.service;

import com.chaohu.campusparttime.dto.*;
import com.chaohu.campusparttime.entity.MessageBoard;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 留言板服务接口
 */
public interface MessageBoardService {

    /**
     * 分页查询留言列表
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    ApiResponse<PageResult<MessageVO>> getMessageList(MessageQueryDTO queryDTO);

    /**
     * 回复留言
     * @param messageId 留言ID
     * @param requestDTO 回复请求
     * @return 操作结果
     */
    ApiResponse<Void> replyMessage(Long messageId, ReplyRequestDTO requestDTO);

    /**
     * 更新回复
     * @param messageId 留言ID
     * @param requestDTO 回复请求
     * @return 操作结果
     */
    ApiResponse<Void> updateReply(Long messageId, ReplyRequestDTO requestDTO);

    /**
     * 删除留言
     * @param messageId 留言ID
     * @return 操作结果
     */
    ApiResponse<Void> deleteMessage(Long messageId);

    /**
     * 批量删除留言
     * @param messageIds 留言ID列表
     * @return 操作结果
     */
    ApiResponse<Void> batchDeleteMessages(List<Long> messageIds);

    /**
     * 获取留言统计信息
     * @return 统计结果
     */
    ApiResponse<MessageStatsDTO> getMessageStats();



    //-----------------------------------

    /**
     * 发布留言
     *
     * @param requestDTO 留言请求数据
     * @return 操作结果
     */
    ApiResponse<Void> addMessage(MessageRequestDTO requestDTO);

    /**
     * 更新留言
     *
     * @param id 留言ID
     * @param requestDTO 留言请求数据
     * @return 操作结果
     */
    ApiResponse<Void> updateMessage(Long id, MessageRequestDTO requestDTO);




}