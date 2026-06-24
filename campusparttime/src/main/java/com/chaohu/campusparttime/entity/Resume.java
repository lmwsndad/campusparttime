// src/main/java/com/chaohu/campusparttime/entity/Resume.java
package com.chaohu.campusparttime.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Resume {
    private Long id;
    private LocalDateTime addtime;
    private String title;
    private String content;
    private Integer completeness;
    private Boolean isDefault;
    private LocalDateTime updateTime;
    private String studentId;
}