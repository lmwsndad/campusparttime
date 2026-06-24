package com.chaohu.campusparttime.dto;

import lombok.Data;

@Data
public class ApplyRequest {
    private Long jobId;
    private String xuehao;
    private String resume;
    private String remarks;

    // 构造方法
    public ApplyRequest() {}

    public ApplyRequest(Long jobId, String xuehao, String resume, String remarks) {
        this.jobId = jobId;
        this.xuehao = xuehao;
        this.resume = resume;
        this.remarks = remarks;
    }
}