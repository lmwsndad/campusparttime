package com.chaohu.campusparttime.controller.Student;

import com.chaohu.campusparttime.dto.ApiResponse;
import com.chaohu.campusparttime.dto.MessageQueryDTO;
import com.chaohu.campusparttime.dto.MessageRequestDTO;
import com.chaohu.campusparttime.dto.PageResult;
import com.chaohu.campusparttime.dto.MessageVO;
import com.chaohu.campusparttime.service.MessageBoardService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 留言板控制器
 */
@RestController
@RequestMapping("/api/message")
@Slf4j
@RequiredArgsConstructor
public class MessageBoardController {

    private final MessageBoardService messageBoardService;

    /**
     * 获取留言列表
     *
     * @param queryDTO 查询条件
     * @return 留言列表
     */
    @GetMapping("/list")
    public ApiResponse<PageResult<MessageVO>> getMessageList(@Validated MessageQueryDTO queryDTO) {
        log.info("获取留言列表，查询参数: {}", queryDTO);
        return messageBoardService.getMessageList(queryDTO);
    }

    /**
     * 发布留言
     *
     * @param requestDTO 留言请求数据
     * @return 操作结果
     */
    @PostMapping
    public ApiResponse<Void> addMessage(@Validated @RequestBody MessageRequestDTO requestDTO) {
        log.info("发布留言，用户ID: {}, 用户名: {}, 内容长度: {}",
                requestDTO.getUserId(), requestDTO.getUsername(), requestDTO.getContent().length());

        // 验证用户ID和用户名
        if (requestDTO.getUserId() == null) {
            return ApiResponse.error(400, "用户ID不能为空");
        }
        if (requestDTO.getUsername() == null || requestDTO.getUsername().trim().isEmpty()) {
            return ApiResponse.error(400, "用户名不能为空");
        }

        return messageBoardService.addMessage(requestDTO);
    }

    /**
     * 更新留言
     *
     * @param id 留言ID
     * @param requestDTO 留言请求数据
     * @return 操作结果
     */
    @PutMapping("/{id}")
    public ApiResponse<Void> updateMessage(@PathVariable Long id,
                                           @Validated @RequestBody MessageRequestDTO requestDTO) {
        log.info("更新留言，ID: {}, 用户ID: {}", id, requestDTO.getUserId());

        // 验证用户ID
        if (requestDTO.getUserId() == null) {
            return ApiResponse.error(400, "用户ID不能为空");
        }

        return messageBoardService.updateMessage(id, requestDTO);
    }

    /**
     * 删除留言
     *
     * @param id 留言ID
     * @return 操作结果
     */
    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteMessage(@PathVariable Long id) {
        log.info("删除留言，ID: {}", id);
        return messageBoardService.deleteMessage(id);
    }
}