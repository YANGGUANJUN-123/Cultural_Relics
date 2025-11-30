// BackupRecordController.java
package com.FZGS.Relic.controller.backstage;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.BackupRecord;
import com.FZGS.Relic.service.BackupRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
/**
 * @Description: 备份记录控制器
 */
@Controller
@RequestMapping("/backstage/backup")
public class BackupRecordController {
    @Autowired
    private BackupRecordService backupRecordService;
/**
 * 获取备份记录列表
 */
@GetMapping("/list")
public String list(Model model,
                   @RequestParam(defaultValue = "1") Integer page,
                   @RequestParam(defaultValue = "10") Integer size) {
    Page<BackupRecord> pageObj = new Page<>(page, size);
    Page<BackupRecord> backupPage = backupRecordService.page(pageObj);
    model.addAttribute("backupPage", backupPage);
    return "backstage/backup_record";
}
/**
 * 启动备份任务
 */
@PostMapping("/start")
@ResponseBody
public Map<String, Object> startBackup() {
    Map<String, Object> result = new HashMap<>();
    try {
        backupRecordService.startBackup();
        result.put("success", true);
        result.put("message", "备份任务已启动");
    } catch (Exception e) {
        e.printStackTrace(); // 添加详细错误日志
        result.put("success", false);
        result.put("message", "备份启动失败: " + e.getMessage());
    }
    return result;
}
/**
 * 删除备份记录
 */

    @DeleteMapping("/delete/{id}")
    @ResponseBody
    public Map<String, Object> deleteBackup(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            backupRecordService.removeById(id);
            result.put("success", true);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }
}
