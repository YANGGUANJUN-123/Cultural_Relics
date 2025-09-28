package com.FZGS.Relic.service;

import com.FZGS.Relic.pojo.RepairRecord;

import java.util.List;
import java.util.Map;

public interface RepairRecordService {
    void addRepairRecord(RepairRecord repairRecord); // 新增修复记录

    List<RepairRecord> getByRid(Integer rid);

    List<RepairRecord> getAll();

    Map<String, Object> pageQuery(Integer pageNum, Integer pageSize);

    void deleteById(Integer id); // 添加删除方法
}
