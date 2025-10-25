// src/main/java/com/FZGS/Relic/service/impl/StorageRoomServiceImpl.java
package com.FZGS.Relic.service.serviceimpl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.FZGS.Relic.pojo.StorageRoom;
import com.FZGS.Relic.mapper.StorageRoomMapper;
import com.FZGS.Relic.service.StorageRoomService;
import org.springframework.stereotype.Service;

@Service
public class StorageRoomServiceImpl extends ServiceImpl<StorageRoomMapper, StorageRoom> implements StorageRoomService {
}
