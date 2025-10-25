// src/main/java/com/FZGS/Relic/entity/RegionRelic.java
package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 地区文物关联实体类
 */
@Data
@TableName("region_relic")
public class RegionRelic {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("region_id")  // 明确指定数据库字段名
    private Long regionId;

    @TableField("relic_id")   // 明确指定数据库字段名
    private Long relicId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
