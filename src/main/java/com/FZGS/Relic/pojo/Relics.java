package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data

public class Relics {
    @TableId
    private Integer rid;
//    文物名字
    private String relicsName;
//    出土年份
    private String year;
//    详情
    private  String productDesc;
//    图片
    private String pImage;
//    类型id
    private Integer teid;
    @TableField(value = "no")
    private Boolean no; // 产品状态  false:关闭  true:开启

//    类型名字
    @TableField(exist = false)
    private Type type;
}
