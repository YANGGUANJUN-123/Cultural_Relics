package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
/**
 * 修复记录实体类
 */
@Data
@TableName("repair_record")
public class RepairRecord {
    @TableId
    private Integer id;
    // 关联文物的id
    private Integer rid;
    // 修复人员
    private String repairer;
    // 修复日期
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date repairDate;
    // 修复内容
    private String content;
    // 修复前照片
    private String beforePhoto;
    // 修复后照片
    private String afterPhoto;
    // 关联的文物对象，数据库表中无此字段，所以标记为不存在于表中
    @TableField(exist = false)
    private Relics relics;
}