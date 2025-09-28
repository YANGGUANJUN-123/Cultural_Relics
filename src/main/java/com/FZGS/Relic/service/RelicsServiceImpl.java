package com.FZGS.Relic.service.impl;

import com.FZGS.Relic.mapper.RelicsMapper;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.service.RelicsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RelicsServiceImpl extends RelicsService {

    @Autowired
    private RelicsMapper relicsMapper;

    @Override
    public List<Relics> getAllRelics() {
        return relicsMapper.selectList(null); // 使用 MyBatis-Plus 的 selectList 方法查询所有数据，若没有使用 MyBatis-Plus，可自定义查询所有文物的方法
    }
}