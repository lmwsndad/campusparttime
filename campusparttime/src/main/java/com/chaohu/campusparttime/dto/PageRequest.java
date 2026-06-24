package com.chaohu.campusparttime.dto;

import lombok.Data;

@Data
public class PageRequest {
    private Integer page;
    private Integer size;
    private String category;
    private String keyword;

    public PageRequest() {
        this.page = 1;
        this.size = 10;
    }

    public PageRequest(Integer page, Integer size) {
        this.page = page != null ? page : 1;
        this.size = size != null ? size : 10;
    }
}