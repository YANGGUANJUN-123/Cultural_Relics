// src/main/java/com/FZGS/Relic/entity/Exhibition.java
package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
/**
 * 展览实体类
 */
@Data
@TableName("exhibition")
public class Exhibition {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String title;

    private String description;
    // 在 Exhibition.java 中修改 coverImage 字段
    @TableField("cover_image")  // 明确指定数据库字段名
    private String coverImage;
    @TableField("start_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") // 匹配前端的"2025-03-01T09:00"格式
    private LocalDateTime startTime;

    @TableField("end_time")
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
    private LocalDateTime endTime;


    private Integer status; // 0:草稿,1:发布,2:下架

    @TableField("is_recommended")
    private Integer isRecommended; // 0:否,1:是

    @TableField("view_count")
    private Integer viewCount;

    @TableField("create_by")
    private Long createBy;
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
