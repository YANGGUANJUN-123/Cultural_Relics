// RelicsService.java
package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.mapper.RelicsMapper;
import com.FZGS.Relic.pojo.Relics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class RelicsService extends ServiceImpl<RelicsMapper, Relics> implements IRelicsService {
    @Autowired
    private RelicsMapper relicsMapper;

    @Override
    public List<Relics> getAllRelics() {
        return relicsMapper.selectList(null);
    }

    @Override
    public Page<Relics> findPage(int page, int size){
        Page<Relics> relicsPage = relicsMapper.findRelicsPage(new Page(page, size));
        return relicsPage;
    }

    @Override
    public void update(Relics relics){
        relicsMapper.updateById(relics);
    }

    @Override
    public void add(Relics relics){
        relicsMapper.insert(relics);
    }

    @Override
    public Relics findOne(int rid){
        return relicsMapper.findOne(rid);
    }

    @Override
    public void updateStatus(Integer rid){
        Relics relics = relicsMapper.selectById(rid);
        relics.setNo(!relics.getNo());
        relicsMapper.updateById(relics);
    }

    @Override
    public Page<Relics> findProduct(Integer teid,String relicstName,int page,int size){
        QueryWrapper<Relics> queryWrapper = new QueryWrapper();
        if (teid != null){
            queryWrapper.eq("teid",teid);
        }
        if (StringUtils.hasText(relicstName)){
            queryWrapper.like("relicstName",relicstName);
        }

        queryWrapper.eq("status",1);
        queryWrapper.orderByDesc("rid");

        Page selectPage = relicsMapper.selectPage(new Page(page, size), queryWrapper);
        return selectPage;
    }

    @Override
    public Relics getById(Integer rid) {
        return relicsMapper.selectById(rid);
    }
}
