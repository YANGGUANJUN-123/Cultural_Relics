package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;
// RelicStorage.java
@Data
@TableName("relic_storage")
public class RelicStorage {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField("relic_id")
    private Long relicId;

    @TableField("storage_room_id")
    private Long storageRoomId;

    private String position;

    @TableField("start_time")
    private LocalDateTime startTime;

    @TableField("end_time")
    private LocalDateTime endTime;

    private Integer status; // 0:存放中,1:已取出

    private String operator;

    private String remark;

    // 非数据库字段，用于显示文物名称
    @TableField(exist = false)
    private String relicName;

    // 非数据库字段，用于显示库房名称
    @TableField(exist = false)
    private String storageRoomName;
}
