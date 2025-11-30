// src/main/java/com/FZGS/Relic/entity/UserExhibitionFavorite.java
package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.time.LocalDateTime;
/**
 * 用户收藏的展馆实体类
 */
@Data
@TableName("user_exhibition_favorite")
public class UserExhibitionFavorite {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("user_id")
    private Long userId;

    @TableField("exhibition_id")
    private Long exhibitionId;

    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}

