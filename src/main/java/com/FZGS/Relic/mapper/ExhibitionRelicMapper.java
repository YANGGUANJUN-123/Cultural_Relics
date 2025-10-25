// ExhibitionRelicMapper.java
package com.FZGS.Relic.mapper;

import com.FZGS.Relic.pojo.ExhibitionRelic;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ExhibitionRelicMapper extends BaseMapper<ExhibitionRelic> {
    // 继承 BaseMapper 提供基本的数据库操作方法
}
