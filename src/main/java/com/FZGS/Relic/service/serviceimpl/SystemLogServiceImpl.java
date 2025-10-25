// SystemLogServiceImpl.java
package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.mapper.SystemLogMapper;
import com.FZGS.Relic.pojo.SystemLog;
import com.FZGS.Relic.service.SystemLogService;
import org.springframework.stereotype.Service;

@Service
public class SystemLogServiceImpl extends ServiceImpl<SystemLogMapper, SystemLog> implements SystemLogService {
}
