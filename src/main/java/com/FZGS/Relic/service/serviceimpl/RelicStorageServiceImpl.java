package com.FZGS.Relic.service.serviceimpl;// RelicStorageService.java

import com.FZGS.Relic.mapper.RelicStorageMapper;
import com.FZGS.Relic.mapper.RelicsMapper;
import com.FZGS.Relic.mapper.StorageRoomMapper;
import com.FZGS.Relic.pojo.RelicStorage;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.pojo.StorageRoom;
import com.FZGS.Relic.service.RelicStorageService;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

// RelicStorageServiceImpl.java
@Service
public class RelicStorageServiceImpl extends ServiceImpl<RelicStorageMapper, RelicStorage>
    implements RelicStorageService {

    @Autowired
    private RelicsMapper relicsMapper;

    @Autowired
    private StorageRoomMapper storageRoomMapper;

    @Override
    public Page<RelicStorage> getPageWithNames(Page<RelicStorage> page, Wrapper<RelicStorage> queryWrapper) {
        // 获取基础分页数据
        Page<RelicStorage> result = this.page(page, queryWrapper);

        // 为每条记录填充文物名称和库房名称
        for (RelicStorage storage : result.getRecords()) {
            // 获取文物名称
            Relics relics = relicsMapper.selectById(storage.getRelicId());
            if (relics != null) {
                storage.setRelicName(relics.getRelicsName());
            }

            // 获取库房名称
            StorageRoom room = storageRoomMapper.selectById(storage.getStorageRoomId());
            if (room != null) {
                storage.setStorageRoomName(room.getName());
            }
        }

        return result;
    }
}
