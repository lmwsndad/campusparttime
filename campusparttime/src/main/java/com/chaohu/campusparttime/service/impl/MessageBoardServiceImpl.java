package com.chaohu.campusparttime.service.impl;

import com.chaohu.campusparttime.dto.*;
import com.chaohu.campusparttime.entity.MessageBoard;
import com.chaohu.campusparttime.mapper.MessageBoardMapper;
import com.chaohu.campusparttime.service.MessageBoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import static com.chaohu.campusparttime.util.IDGenerator.generateId;

/**
 * 留言板服务实现类
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class MessageBoardServiceImpl implements MessageBoardService {

    private final MessageBoardMapper messageBoardMapper;
    // 使用原子类生成ID，避免并发问题
    private final AtomicLong idGenerator = new AtomicLong(System.currentTimeMillis());

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public ApiResponse<PageResult<MessageVO>> getMessageList(MessageQueryDTO queryDTO) {
        try {
            // 处理日期范围
            if (queryDTO.getDateRange() != null && queryDTO.getDateRange().length == 2) {
                String startDate = queryDTO.getDateRange()[0];
                String endDate = queryDTO.getDateRange()[1];
                if (startDate != null && !startDate.isEmpty()) {
                    queryDTO.setStartTime(LocalDateTime.parse(startDate + " 00:00:00", DATE_TIME_FORMATTER));
                }
                if (endDate != null && !endDate.isEmpty()) {
                    queryDTO.setEndTime(LocalDateTime.parse(endDate + " 23:59:59", DATE_TIME_FORMATTER));
                }
            }

            // 计算分页偏移量
            int offset = (queryDTO.getPage() - 1) * queryDTO.getSize();
            queryDTO.setOffset(offset);

            // 查询留言列表
            List<MessageVO> messageList = messageBoardMapper.selectMessageList(queryDTO);

            // 处理回复状态和回复信息
            messageList.forEach(message -> {
                boolean hasReply = message.getReply() != null && !message.getReply().trim().isEmpty();
                message.setReplied(hasReply);

                if (hasReply && message.getReplyTime() != null) {
                    MessageVO.ReplyInfo replyInfo = new MessageVO.ReplyInfo();
                    // 解析回复内容格式：管理员名称:回复内容
                    String replyContent = message.getReply();
                    if (replyContent.contains(":")) {
                        String[] parts = replyContent.split(":", 2);
                        replyInfo.setAdminName(parts[0]);
                        replyInfo.setContent(parts[1]);
                    } else {
                        replyInfo.setAdminName("管理员");
                        replyInfo.setContent(replyContent);
                    }
                    replyInfo.setCreateTime(message.getReplyTime());
                    message.setReplyInfo(replyInfo);
                }
            });

            // 查询总数
            long total = messageBoardMapper.countMessages(queryDTO);

            // 构建分页结果
            PageResult<MessageVO> pageResult = new PageResult<>();
            pageResult.setList(messageList);
            pageResult.setTotal(total);
            pageResult.setPage(queryDTO.getPage());
            pageResult.setSize(queryDTO.getSize());

            return ApiResponse.success(pageResult);

        } catch (Exception e) {
            log.error("获取留言列表失败", e);
            return ApiResponse.error(500, "获取留言列表失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> replyMessage(Long messageId, ReplyRequestDTO requestDTO) {
        try {
            // 检查留言是否存在
            MessageBoard message = messageBoardMapper.selectById(messageId);
            if (message == null) {
                return ApiResponse.error(404, "留言不存在");
            }

            // 构建回复内容格式：管理员名称:回复内容
            String replyContent = requestDTO.getAdminName() + ":" + requestDTO.getContent();

            // 更新回复
            int result = messageBoardMapper.updateReply(messageId, replyContent);
            if (result > 0) {
                log.info("回复留言成功，留言ID: {}, 管理员: {}", messageId, requestDTO.getAdminName());
                return ApiResponse.success("回复成功",null);
            } else {
                return ApiResponse.error(500, "回复失败");
            }

        } catch (Exception e) {
            log.error("回复留言失败，留言ID: {}", messageId, e);
            return ApiResponse.error(500, "回复失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> updateReply(Long messageId, ReplyRequestDTO requestDTO) {
        try {
            // 检查留言是否存在
            MessageBoard message = messageBoardMapper.selectById(messageId);
            if (message == null) {
                return ApiResponse.error(404, "留言不存在");
            }

            if (message.getReply() == null || message.getReply().trim().isEmpty()) {
                return ApiResponse.error(400, "该留言尚未回复，无法更新");
            }

            // 构建回复内容格式：管理员名称:回复内容
            String replyContent = requestDTO.getAdminName() + ":" + requestDTO.getContent();

            // 更新回复
            int result = messageBoardMapper.updateReply(messageId, replyContent);
            if (result > 0) {
                log.info("更新回复成功，留言ID: {}, 管理员: {}", messageId, requestDTO.getAdminName());
                return ApiResponse.success("更新回复成功",null);
            } else {
                return ApiResponse.error(500, "更新回复失败");
            }

        } catch (Exception e) {
            log.error("更新回复失败，留言ID: {}", messageId, e);
            return ApiResponse.error(500, "更新回复失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> deleteMessage(Long messageId) {
        try {
            // 检查留言是否存在
            MessageBoard message = messageBoardMapper.selectById(messageId);
            if (message == null) {
                return ApiResponse.error(404, "留言不存在");
            }

            int result = messageBoardMapper.deleteById(messageId);
            if (result > 0) {
                log.info("删除留言成功，留言ID: {}", messageId);
                return ApiResponse.success("删除成功",null);
            } else {
                return ApiResponse.error(500, "删除失败");
            }

        } catch (Exception e) {
            log.error("删除留言失败，留言ID: {}", messageId, e);
            return ApiResponse.error(500, "删除失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> batchDeleteMessages(List<Long> messageIds) {
        try {
            if (messageIds == null || messageIds.isEmpty()) {
                return ApiResponse.error(400, "请选择要删除的留言");
            }

            int result = messageBoardMapper.batchDelete(messageIds);
            if (result > 0) {
                log.info("批量删除留言成功，删除数量: {}", result);
                return ApiResponse.success("批量删除成功",null);
            } else {
                return ApiResponse.error(500, "批量删除失败");
            }

        } catch (Exception e) {
            log.error("批量删除留言失败", e);
            return ApiResponse.error(500, "批量删除失败");
        }
    }

    @Override
    public ApiResponse<MessageStatsDTO> getMessageStats() {
        try {
            MessageStatsDTO stats = messageBoardMapper.selectMessageStats();
            return ApiResponse.success(stats);
        } catch (Exception e) {
            log.error("获取留言统计失败", e);
            return ApiResponse.error(500, "获取统计信息失败");
        }
    }


    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> addMessage(MessageRequestDTO requestDTO) {
        try {
            // 验证必要参数
            if (requestDTO.getUserId() == null) {
                return ApiResponse.error(400, "用户ID不能为空");
            }
            if (requestDTO.getUsername() == null || requestDTO.getUsername().trim().isEmpty()) {
                return ApiResponse.error(400, "用户名不能为空");
            }

            // 创建留言实体
            MessageBoard message = new MessageBoard();
            message.setId(generateId());
            message.setUserid(requestDTO.getUserId());
            message.setUsername(requestDTO.getUsername());
            message.setContent(requestDTO.getContent());
            message.setMessageType(requestDTO.getMessageType());
            message.setStatus("pending");
            message.setAddtime(LocalDateTime.now());

            // 保存留言
            int result = messageBoardMapper.insert(message);
            if (result > 0) {
                log.info("发布留言成功，用户ID: {}, 用户名: {}, 内容: {}",
                        requestDTO.getUserId(), requestDTO.getUsername(), requestDTO.getContent());
                return ApiResponse.success("留言发布成功", null);
            } else {
                return ApiResponse.error(500, "发布留言失败");
            }

        } catch (Exception e) {
            log.error("发布留言失败，用户ID: {}", requestDTO.getUserId(), e);
            return ApiResponse.error(500, "发布留言失败");
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ApiResponse<Void> updateMessage(Long messageId, MessageRequestDTO requestDTO) {
        try {
            // 检查留言是否存在
            MessageBoard message = messageBoardMapper.selectById(messageId);
            if (message == null) {
                return ApiResponse.error(404, "留言不存在");
            }

            // 检查权限（只能修改自己的留言）
            if (!message.getUserid().equals(requestDTO.getUserId())) {
                return ApiResponse.error(403, "无权修改此留言");
            }

            // 检查是否已回复（已回复的留言不能修改）
            if (message.getReply() != null && !message.getReply().trim().isEmpty()) {
                return ApiResponse.error(400, "留言已被回复，无法修改");
            }

            // 更新留言内容
            int result = messageBoardMapper.updateContent(messageId, requestDTO.getContent());

            if (result > 0) {
                log.info("更新留言成功，留言ID: {}, 用户ID: {}", messageId, requestDTO.getUserId());
                return ApiResponse.success("留言修改成功", null);
            } else {
                return ApiResponse.error(500, "更新留言失败");
            }

        } catch (Exception e) {
            log.error("更新留言失败，留言ID: {}", messageId, e);
            return ApiResponse.error(500, "更新留言失败");
        }
    }


    /**
     * 生成唯一ID
     */
    private Long generateId() {
        return idGenerator.incrementAndGet();
    }
}