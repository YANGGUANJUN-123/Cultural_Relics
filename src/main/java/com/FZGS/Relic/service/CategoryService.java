package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.mapper.CategoryMapper;
import com.FZGS.Relic.pojo.Category;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
/**
 * 类型服务类
 */
@Service
@Transactional
public class CategoryService {
    @Autowired
    private CategoryMapper categoryMapper;

    public Page<Category> findPage(int page, int size){
        return categoryMapper.selectPage(new Page(page,size),null);
    }

    public void add(Category category){
        categoryMapper.insert(category);
    }

    public Category findById(Integer cid){
        return categoryMapper.selectById(cid);
    }

    public void update(Category category){
        categoryMapper.updateById(category);
    }

    public void delete(Integer cid){
        categoryMapper.deleteById(cid);
    }

    // 查询所有
    public List<Category> findAll(){
        return categoryMapper.selectList(null);
    }
}
