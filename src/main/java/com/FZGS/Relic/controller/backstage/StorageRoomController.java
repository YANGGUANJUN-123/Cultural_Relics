// StorageRoomController.java
package com.FZGS.Relic.controller.backstage;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.StorageRoom;
import com.FZGS.Relic.service.StorageRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/backstage/storage")
public class StorageRoomController {

    @Autowired
    private StorageRoomService storageRoomService;

    /**
     * 库房列表页面
     */
@GetMapping("/list")
public String list(Model model,
                   @RequestParam(defaultValue = "1") Integer page,
                   @RequestParam(defaultValue = "10") Integer size,
                   @RequestParam(required = false) String name) {  // 确保参数名为 name
    Page<StorageRoom> pageObj = new Page<>(page, size);
    QueryWrapper<StorageRoom> queryWrapper = new QueryWrapper<>();
    if (name != null && !name.isEmpty()) {
        queryWrapper.like("name", name);  // 确保查询字段名为数据库中的字段名
    }
    Page<StorageRoom> storagePage = storageRoomService.page(pageObj, queryWrapper);
    model.addAttribute("storagePage", storagePage);
    model.addAttribute("name", name);  // 确保回传搜索参数
    return "backstage/storage_room_list";
}



    /**
     * 跳转到添加库房页面
     */
    @GetMapping("/add")
    public String add() {
        return "backstage/storage_room_add";
    }

    /**
     * 保存库房信息
     */
    // StorageRoomController.java 中的保存和更新方法需要调整
@PostMapping("/save")
@ResponseBody
public Map<String, Object> save(@RequestBody StorageRoom storageRoom) {
    Map<String, Object> result = new HashMap<>();
    try {
        storageRoom.setCreateTime(LocalDateTime.now());
        storageRoom.setUpdateTime(LocalDateTime.now());
        storageRoomService.save(storageRoom);
        result.put("success", true);
        result.put("message", "保存成功");
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "保存失败: " + e.getMessage());
    }
    return result;
}

@PostMapping("/update")
@ResponseBody
public Map<String, Object> update(@RequestBody StorageRoom storageRoom) {
    Map<String, Object> result = new HashMap<>();
    try {
        storageRoom.setUpdateTime(LocalDateTime.now());
        storageRoomService.updateById(storageRoom);
        result.put("success", true);
        result.put("message", "更新成功");
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "更新失败: " + e.getMessage());
    }
    return result;
}


    /**
     * 跳转到编辑库房页面
     */
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        StorageRoom storageRoom = storageRoomService.getById(id);
        model.addAttribute("storageRoom", storageRoom);
        return "backstage/storage_room_edit";
    }

    /**
     * 删除库房
     */
    @GetMapping("/delete/{id}")
    @ResponseBody
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> result = new HashMap<>();
        try {
            storageRoomService.removeById(id);
            result.put("success", true);
            result.put("message", "删除成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "删除失败: " + e.getMessage());
        }
        return result;
    }

    /**
     * 更改库房状态
     */
    @GetMapping("/changeStatus/{id}/{status}")
    @ResponseBody
    public Map<String, Object> changeStatus(@PathVariable Long id, @PathVariable Integer status) {
        Map<String, Object> result = new HashMap<>();
        try {
            StorageRoom storageRoom = new StorageRoom();
            storageRoom.setId(id);
            storageRoom.setStatus(status);
            storageRoom.setUpdateTime(LocalDateTime.now());
            storageRoomService.updateById(storageRoom);
            result.put("success", true);
            result.put("message", "状态更新成功");
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "状态更新失败: " + e.getMessage());
        }
        return result;
    }
}
