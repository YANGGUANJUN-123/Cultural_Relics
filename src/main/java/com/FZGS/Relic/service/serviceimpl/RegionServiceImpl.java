package com.FZGS.Relic.service.serviceimpl;

// src/main/java/com/FZGS/Relic/service/impl/RegionServiceImpl.java

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.pojo.Region;
import com.FZGS.Relic.mapper.RegionMapper;
import com.FZGS.Relic.service.RegionService;
import org.springframework.stereotype.Service;

/**
 * 地区实现类
 */
@Service
public class RegionServiceImpl extends ServiceImpl<RegionMapper, Region> implements RegionService {
}
