// src/main/java/com/FZGS/Relic/entity/ExhibitionRelic.java
package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
/**
 * 展览和文物关联实体类
 */
@Data
@TableName("exhibition_relic")
public class ExhibitionRelic {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("exhibition_id")  // 明确指定数据库字段名
    private Long exhibitionId;

    @TableField("relic_id")  // 明确指定数据库字段名
    private Long relicId;

    @TableField("sort_order")  // 明确指定数据库字段名
    private Integer sortOrder;
}
