package com.FZGS.Relic.pojo;

import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
/**
 * 分类
 */
@Data
public class Category{
    @TableId
    private Integer cid; //分类id
    private String cname; //分类名称
}
