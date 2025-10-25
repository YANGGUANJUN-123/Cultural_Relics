// src/main/java/com/FZGS/Relic/mapper/ExhibitionMapper.java
package com.FZGS.Relic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.FZGS.Relic.pojo.Exhibition;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ExhibitionMapper extends BaseMapper<Exhibition> {
    /**
     * 查询用户收藏的展览列表
     * @param userId 用户ID
     * @param page 分页对象
     * @return 分页结果
     */
    Page<Exhibition> selectUserFavoriteExhibitions(@Param("userId") Long userId, Page<Exhibition> page);
}


