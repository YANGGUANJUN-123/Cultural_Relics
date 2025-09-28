package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.mapper.TypeMapper;
import com.FZGS.Relic.pojo.Type;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeService {
    @Autowired
    private TypeMapper typeMapper;

    public Page<Type> findPage(int page, int size){
        return typeMapper.selectPage(new Page(page,size),null);
    }

    public void add(Type type){
        typeMapper.insert(type);
    }

    public Type findById(Integer rid){
        return typeMapper.selectById(rid);
    }

    public void update(Type type){
        typeMapper.updateById(type);
    }

    public void delete(Integer rid){
        typeMapper.deleteById(rid);
    }

    public List<Type> findAll(){
        return typeMapper.selectList(null);
    }
}
