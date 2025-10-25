package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
// StorageRoom.java 需要修改字段映射
@Data
@TableName("storage_room")
public class StorageRoom {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String name;
    private String code;
    private String location;
    private Integer capacity;

    @TableField("used_capacity")  // 显式指定数据库列名
    private Integer usedCapacity;

    private String manager;
    private String phone;
    private Integer status;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_time")
    private LocalDateTime updateTime;
}
