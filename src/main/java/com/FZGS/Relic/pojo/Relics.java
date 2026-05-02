package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 文物实体类
 */
@Data

public class Relics {
    @TableId
    private Integer rid;
//    文物名字
    private String relicsName;
//    出土年份
    private String year;
//    详情
    @TableField(value = "productDesc", typeHandler = org.apache.ibatis.type.StringTypeHandler.class)
    private String productDesc;
//    图片
    private String pImage;
//    类型id
    private Integer teid;
    @TableField(value = "no")
    private Boolean no; // 产品状态  false:关闭  true:开启
    // 在 Relics.java 中添加
//    @TableField(value = "create_time", fill = FieldFill.INSERT)
//    private LocalDateTime createTime;
//    类型名字
    @TableField(exist = false)
    private Type type;

    // 添加 getter 方法（如果 Lombok @Data 没有正确生成）
    public String getPImage() {
        return this.pImage;
    }

    // 必须有对应的 setter 方法
    public void setPImage(String pImage) {
        this.pImage = pImage;  // 正确：使用参数名
    }

}
