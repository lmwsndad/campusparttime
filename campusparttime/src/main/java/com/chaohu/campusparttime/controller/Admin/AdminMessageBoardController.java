package com.chaohu.campusparttime.controller.Admin;

import com.chaohu.campusparttime.dto.*;
import com.chaohu.campusparttime.service.MessageBoardService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * 留言板管理控制器
 */
@RestController
@RequestMapping("/api/admin/messages")
@RequiredArgsConstructor
@Validated
public class AdminMessageBoardController {

    private final MessageBoardService messageBoardService;

    /**
     * 获取留言列表
     * @param queryDTO 查询条件
     * @return 留言列表
     */
    @GetMapping
    public ApiResponse<PageResult<MessageVO>> getMessageList(@Valid MessageQueryDTO queryDTO) {
        return messageBoardService.getMessageList(queryDTO);
    }

    /**
     * 回复留言
     * @param messageId 留言ID
     * @param requestDTO 回复请求
     * @return 操作结果
     */
    @PostMapping("/{messageId}/reply")
    public ApiResponse<Void> replyMessage(
            @PathVariable @NotNull(message = "留言ID不能为空") Long messageId,
            @Valid @RequestBody ReplyRequestDTO requestDTO) {
        return messageBoardService.replyMessage(messageId, requestDTO);
    }

    /**
     * 更新回复
     * @param messageId 留言ID
     * @param requestDTO 回复请求
     * @return 操作结果
     */
    @PutMapping("/{messageId}/reply")
    public ApiResponse<Void> updateReply(
            @PathVariable @NotNull(message = "留言ID不能为空") Long messageId,
            @Valid @RequestBody ReplyRequestDTO requestDTO) {
        return messageBoardService.updateReply(messageId, requestDTO);
    }

    /**
     * 删除留言
     * @param messageId 留言ID
     * @return 操作结果
     */
    @DeleteMapping("/{messageId}")
    public ApiResponse<Void> deleteMessage(
            @PathVariable @NotNull(message = "留言ID不能为空") Long messageId) {
        return messageBoardService.deleteMessage(messageId);
    }

    /**
     * 批量删除留言
     * @param messageIds 留言ID列表
     * @return 操作结果
     */
    @DeleteMapping("/batch")
    public ApiResponse<Void> batchDeleteMessages(@RequestBody List<Long> messageIds) {
        return messageBoardService.batchDeleteMessages(messageIds);
    }

    /**
     * 获取留言统计信息
     * @return 统计结果
     */
    @GetMapping("/stats")
    public ApiResponse<MessageStatsDTO> getMessageStats() {
        return messageBoardService.getMessageStats();
    }
}