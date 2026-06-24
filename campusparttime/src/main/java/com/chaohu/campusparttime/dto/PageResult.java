package com.chaohu.campusparttime.dto;

import lombok.Data;
import java.util.List;

/**
 * 分页结果类
 */
@Data
public class PageResult<T> {
    /**
     * 数据列表
     */
    private List<T> list;

    /**
     * 总记录数
     */
    private Long total;

    /**
     * 当前页
     */
    private Integer page;

    /**
     * 每页大小
     */
    private Integer size;

    /**
     * 总页数
     */
    public Long getPages() {
        if (size == null || size == 0) {
            return 0L;
        }
        return (total + size - 1) / size;
    }
}