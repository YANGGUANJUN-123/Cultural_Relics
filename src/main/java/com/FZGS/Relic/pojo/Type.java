package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
/**
 * 文物类型
 * @author FZGS
 * @description
 */

@Data
@TableName("type")
public class Type {
    @TableId
//    分类 id
    private  Integer teid;
//    分类名称
    private String typeName;

}
