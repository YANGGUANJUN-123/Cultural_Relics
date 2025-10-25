// RelicService.java
package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.FZGS.Relic.pojo.Relics;

public interface RelicService extends IService<Relics> {
    Relics getRelicById(int rid);
}
