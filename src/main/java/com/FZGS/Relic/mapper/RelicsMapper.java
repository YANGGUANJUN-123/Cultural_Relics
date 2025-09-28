package com.FZGS.Relic.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Relics;
import org.apache.ibatis.annotations.Param;

public interface RelicsMapper extends BaseMapper<Relics> {
    Page<Relics> findRelicsPage(Page<Relics> page);
    Relics findOne(int rid);
    int findFavoriteByPidAndMid(@Param("pid") Integer pid, @Param("mid") Integer mid);


    void addFavorite(@Param("pid") Integer pid,@Param("mid") Integer mid);
    void delFavorite(@Param("pid") Integer pid,@Param("mid") Integer mid);

    Page<Relics> findMemberFavorite(Page<Relics> page,Integer mid);
}
