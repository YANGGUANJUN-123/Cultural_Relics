package com.FZGS.Relic.mapper;

import com.FZGS.Relic.pojo.UserExhibitionFavorite;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserExhibitionFavoriteMapper extends BaseMapper<UserExhibitionFavorite> {
    // 继承 BaseMapper 提供基本的数据库操作方法
}