package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.mapper.RelicsMapper;
import com.FZGS.Relic.pojo.Relics;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class RelicsService {
    @Autowired
    private RelicsMapper relicsMapper;


    public List<Relics> getAllRelics() {
        return relicsMapper.selectList(null); // 使用 MyBatis-Plus 的 selectList 方法查询所有数据，若没有使用 MyBatis-Plus，可自定义查询所有文物的方法
    }

    public Page<Relics> findPage(int page, int size){
        Page<Relics> relicsPage = relicsMapper.findRelicsPage(new Page(page, size));
        return relicsPage;
    }
    public void update(Relics relics){
        relicsMapper.updateById(relics);
    }

    public void add(Relics relics){
        relicsMapper.insert(relics);
    }

    public Relics findOne(int rid){
        return relicsMapper.findOne(rid);
    }


    public void updateStatus(Integer rid){
        Relics relics = relicsMapper.selectById(rid);
        relics.setNo(!relics.getNo());
        relicsMapper.updateById(relics);
    }

    public Page<Relics> findProduct(Integer teid,String relicstName,int page,int size){
        QueryWrapper<Relics> queryWrapper = new QueryWrapper();
        if (teid != null){
            queryWrapper.eq("teid",teid);
        }
        if (StringUtils.hasText(relicstName)){
            queryWrapper.like("relicstName",relicstName);
        }

        queryWrapper.eq("status",1);
        // 倒序排列
        queryWrapper.orderByDesc("rid");

        Page selectPage = relicsMapper.selectPage(new Page(page, size), queryWrapper);
        return selectPage;
    }


    public Relics getById(Integer rid) {
        return relicsMapper.selectById(rid);
    }
}
