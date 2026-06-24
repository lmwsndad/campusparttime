package com.chaohu.campusparttime.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("job_category")
public class JobCategory {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField(value = "addtime", fill = FieldFill.INSERT)
    private LocalDateTime addtime;

    @TableField("jianzhifenlei")
    private String jianzhifenlei;

    @TableField("image")
    private String image;
}
