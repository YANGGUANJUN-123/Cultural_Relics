package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
/**
 * 文物类型
 * @author FZGS
 * @description
 */

@Data
public class Type {
    @TableId
//    分类id
    private  Integer teid;
//    分类名称
    private String typeName;

}
