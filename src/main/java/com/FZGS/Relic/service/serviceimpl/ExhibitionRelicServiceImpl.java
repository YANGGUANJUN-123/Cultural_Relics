// ExhibitionRelicServiceImpl.java
package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.pojo.ExhibitionRelic;
import com.FZGS.Relic.mapper.ExhibitionRelicMapper;
import com.FZGS.Relic.service.ExhibitionRelicService;
import org.springframework.stereotype.Service;

@Service
public class ExhibitionRelicServiceImpl extends ServiceImpl<ExhibitionRelicMapper, ExhibitionRelic>
    implements ExhibitionRelicService {
    // 继承 BaseService 提供基本的 CRUD 操作
}
