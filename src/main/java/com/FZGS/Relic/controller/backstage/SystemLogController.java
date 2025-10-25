// SystemLogController.java
package com.FZGS.Relic.controller.backstage;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.SystemLog;
import com.FZGS.Relic.service.SystemLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
// SystemLogController.java
@Controller
@RequestMapping("/backstage/log")
public class SystemLogController {

    @Autowired
    private SystemLogService systemLogService;

    @GetMapping("/list")
    public String listLogs(Model model,
                           @RequestParam(defaultValue = "1") Integer page,
                           @RequestParam(defaultValue = "10") Integer size,
                           @RequestParam(required = false) String username,
                           @RequestParam(required = false) String startTime,
                           @RequestParam(required = false) String endTime) {
        Page<SystemLog> pageObj = new Page<>(page, size);

        // 构建查询条件
        QueryWrapper<SystemLog> queryWrapper = new QueryWrapper<>();
        if (username != null && !username.isEmpty()) {
            queryWrapper.like("username", username);
        }
        if (startTime != null && !startTime.isEmpty()) {
            queryWrapper.ge("create_time", startTime);
        }
        if (endTime != null && !endTime.isEmpty()) {
            queryWrapper.le("create_time", endTime);
        }

        Page<SystemLog> logPage = systemLogService.page(pageObj, queryWrapper);
        model.addAttribute("logPage", logPage);
        model.addAttribute("username", username);
        model.addAttribute("startTime", startTime);
        model.addAttribute("endTime", endTime);

        return "backstage/system_log";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        systemLogService.removeById(id);
        return "redirect:/backstage/log/list";
    }

    @PostMapping("/deleteBatch")
    @ResponseBody
    public Map<String, Object> deleteBatch(@RequestBody List<Long> ids) {
        Map<String, Object> result = new HashMap<>();
        try {
            systemLogService.removeBatchByIds(ids);
            result.put("success", true);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }
    // SystemLogController.java
@PostMapping("/deleteAll")
@ResponseBody
public Map<String, Object> deleteAll() {
    Map<String, Object> result = new HashMap<>();
    try {
        // 删除所有系统日志记录
        systemLogService.remove(new QueryWrapper<SystemLog>());
        result.put("success", true);
        result.put("message", "所有日志删除成功");
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "删除失败: " + e.getMessage());
    }
    return result;
}

}
