// RelicStorageController.java
package com.FZGS.Relic.controller.backstage;

import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.pojo.StorageRoom;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.RelicStorage;
import com.FZGS.Relic.service.RelicStorageService;
import com.FZGS.Relic.service.StorageRoomService;
import com.FZGS.Relic.service.RelicService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/**
 * @author FZGS
 * @date 2023/05/05
 * @description
 */
@Controller
@RequestMapping("/backstage/storage/relic")
public class RelicStorageController {

    @Autowired
    private RelicStorageService relicStorageService;

    @Autowired
    private StorageRoomService storageRoomService;

    @Autowired
    private RelicService relicService;

    /**
     * 文物存放记录列表页面
     */
    @GetMapping("/list")
    public String list(Model model,
                       @RequestParam(defaultValue = "1") Integer page,
                       @RequestParam(defaultValue = "10") Integer size) {
        Page<RelicStorage> pageObj = new Page<>(page, size);
        Page<RelicStorage> relicStoragePage = relicStorageService.getPageWithNames(pageObj, new QueryWrapper<>());
        model.addAttribute("relicStoragePage", relicStoragePage);
        return "backstage/relic_storage_list";
    }

    /**
     * 跳转到添加文物存放记录页面
     */
    @GetMapping("/add")
    public String add(Model model) {
        // 获取所有可用的库房列表用于下拉选择
        QueryWrapper<StorageRoom> roomQueryWrapper = new QueryWrapper<>();
        roomQueryWrapper.eq("status", 0); // 只显示正常状态的库房
        List<StorageRoom> storageRooms = storageRoomService.list(roomQueryWrapper);
        model.addAttribute("storageRooms", storageRooms);
        return "backstage/relic_storage_add";
    }

    /**
     * 保存文物存放记录
     */
    @PostMapping("/save")
    @ResponseBody
    public Map<String, Object> save(@RequestBody RelicStorage relicStorage) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 设置默认值
            relicStorage.setStartTime(LocalDateTime.now());
            relicStorage.setStatus(0); // 默认状态为存放中

            // 根据文物ID获取文物名称
            Relics relics = relicService.getById(relicStorage.getRelicId());
            if (relics == null) {
                result.put("success", false);
                result.put("message", "文物不存在");
                return result;
            }

            // 根据库房ID获取库房名称
            StorageRoom storageRoom = storageRoomService.getById(relicStorage.getStorageRoomId());
            if (storageRoom == null) {
                result.put("success", false);
                result.put("message", "库房不存在");
                return result;
            }

            // 设置文物名称和库房名称
            relicStorage.setRelicName(relics.getRelicsName());
            relicStorage.setStorageRoomName(storageRoom.getName());

            relicStorageService.save(relicStorage);
            result.put("success", true);
            result.put("message", "保存成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "保存失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 跳转到编辑文物存放记录页面
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        RelicStorage relicStorage = relicStorageService.getById(id);
        QueryWrapper<StorageRoom> roomQueryWrapper = new QueryWrapper<>();
        roomQueryWrapper.eq("status", 0); // 只显示正常状态的库房
        List<StorageRoom> storageRooms = storageRoomService.list(roomQueryWrapper);
        model.addAttribute("relicStorage", relicStorage);
        model.addAttribute("storageRooms", storageRooms);
        return "backstage/relic_storage_edit";
    }

    /**
     * 更新文物存放记录
     */
    @PostMapping("/update")
    @ResponseBody
    public Map<String, Object> update(@RequestBody RelicStorage relicStorage) {
        Map<String, Object> result = new HashMap<>();
        try {
            // 根据文物ID获取文物名称
            Relics relics = relicService.getById(relicStorage.getRelicId());
            if (relics == null) {
                result.put("success", false);
                result.put("message", "文物不存在");
                return result;
            }

            // 根据库房ID获取库房名称
            StorageRoom storageRoom = storageRoomService.getById(relicStorage.getStorageRoomId());
            if (storageRoom == null) {
                result.put("success", false);
                result.put("message", "库房不存在");
                return result;
            }

            // 设置文物名称和库房名称
            relicStorage.setRelicName(relics.getRelicsName());
            relicStorage.setStorageRoomName(storageRoom.getName());

            relicStorageService.updateById(relicStorage);
            result.put("success", true);
            result.put("message", "更新成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "更新失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 删除文物存放记录
     */
    @GetMapping("/delete/{id}")
    @ResponseBody
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            relicStorageService.removeById(id);
            result.put("success", true);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 取出文物
     */
    @GetMapping("/takeOut/{id}")
    @ResponseBody
    public Map<String, Object> takeOut(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            RelicStorage relicStorage = new RelicStorage();
            relicStorage.setId(id);
            relicStorage.setStatus(1); // 已取出
            relicStorage.setEndTime(LocalDateTime.now());
            relicStorageService.updateById(relicStorage);
            result.put("success", true);
            result.put("message", "文物已取出");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "操作失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 根据文物ID获取文物名称
     */
    @GetMapping("/getRelicName/{relicId}")
    @ResponseBody
    public Map<String, Object> getRelicName(@PathVariable Long relicId) {
        Map<String, Object> result = new HashMap<>();
        try {
            Relics relics = relicService.getById(relicId);
            if (relics != null) {
                result.put("success", true);
                result.put("relicName", relics.getRelicsName());
            } else {
                result.put("success", false);
                result.put("message", "文物不存在");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "查询失败: " + e.getMessage());
        }
        return result;
    }
}
