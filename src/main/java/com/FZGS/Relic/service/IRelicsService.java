// IRelicsService.java
package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Relics;

import java.util.List;
/**
 * 文物服务接口
 */
public interface IRelicsService extends IService<Relics> {
    List<Relics> getAllRelics();
    Page<Relics> findPage(int page, int size);
    void update(Relics relics);
    void add(Relics relics);
    Relics findOne(int rid);
    void updateStatus(Integer rid);
    Page<Relics> findProduct(Integer teid, String relicstName, int page, int size);
    Relics getById(Integer rid);
}
