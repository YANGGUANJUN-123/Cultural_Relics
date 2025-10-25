// src/main/java/com/FZGS/Relic/service/impl/ExhibitionServiceImpl.java
package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.pojo.Exhibition;
import com.FZGS.Relic.mapper.ExhibitionMapper;
import com.FZGS.Relic.service.ExhibitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
/**
 * 展览服务实现类
 */
@Service
public class ExhibitionServiceImpl extends ServiceImpl<ExhibitionMapper, Exhibition> implements ExhibitionService {
    @Autowired
    private ExhibitionMapper exhibitionMapper;

    @Override
    public Page<Exhibition> getUserFavoriteExhibitions(Long userId, Page<Exhibition> page) {
        return exhibitionMapper.selectUserFavoriteExhibitions(userId, page);
    }
}

