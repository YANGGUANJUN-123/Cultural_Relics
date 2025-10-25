// src/main/java/com/FZGS/Relic/service/ExhibitionService.java
package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.FZGS.Relic.pojo.Exhibition;

import java.util.List;
import java.util.Map;

/**
 * 展览服务接口
 */
public interface ExhibitionService extends IService<Exhibition> {
    /**
     * 获取用户收藏的展览列表
     * @param userId 用户ID
     * @param page 分页对象
     * @return 分页结果
     */
    Page<Exhibition> getUserFavoriteExhibitions(Long userId, Page<Exhibition> page);

}

