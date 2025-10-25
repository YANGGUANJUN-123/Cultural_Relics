// RelicServiceImpl.java
package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.mapper.RelicsMapper;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.service.RelicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RelicServiceImpl extends ServiceImpl<RelicsMapper, Relics> implements RelicService {
    @Autowired
    private RelicsMapper relicsMapper;

    @Override
    public Relics getRelicById(int rid) {
        return relicsMapper.findOne(rid);
    }
}
