// src/main/java/com/FZGS/Relic/entity/Region.java
package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 地区实体类
 */
@Data
@TableName("region")
public class Region {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;

    private String code;
    @TableField("parent_id")  // 明确指定数据库字段名
    private Long parentId;

    private Integer level;


    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
