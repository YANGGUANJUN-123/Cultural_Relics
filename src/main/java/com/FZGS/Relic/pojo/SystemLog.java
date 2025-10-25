package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
// SystemLog.java

@Data
@TableName("system_log")
public class SystemLog {
    @TableId(type = IdType.AUTO)
    private Long id;

    private String username;
    private String method;
    private String params;

    @TableField("user_agent")
    private String userAgent;

    private Long time;
    private Integer status = 1;

    @TableField("log_level")  // 显式指定数据库列名
    private String logLevel = "INFO";

    @TableField("create_time")
    private LocalDateTime createTime;
}

