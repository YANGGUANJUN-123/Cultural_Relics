package com.FZGS.Relic.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.FZGS.Relic.pojo.BackupRecord;

public interface BackupRecordService extends IService<BackupRecord> {
    void startBackup();
}
