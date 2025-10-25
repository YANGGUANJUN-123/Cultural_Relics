package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.FZGS.Relic.pojo.RelicStorage;

public interface RelicStorageService extends IService<RelicStorage> {
    Page<RelicStorage> getPageWithNames(Page<RelicStorage> page, Wrapper<RelicStorage> queryWrapper);
}