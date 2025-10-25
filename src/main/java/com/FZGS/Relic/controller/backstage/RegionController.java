// src/main/java/com/FZGS/Relic/controller/backstage/RegionController.java
package com.FZGS.Relic.controller.backstage;

import com.FZGS.Relic.mapper.RegionRelicMapper;
import com.FZGS.Relic.pojo.RegionRelic;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.service.RelicsService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Region;
import com.FZGS.Relic.service.RegionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 地区控制器
 */
@Controller
@RequestMapping("/backstage/region")
public class RegionController {

    @Autowired
    private RegionService regionService;
    @Autowired
    private RelicsService relicsService;
    // 地区列表页面
    @GetMapping("/all")
    public String listRegionsPage(Model model,
                                  @RequestParam(defaultValue = "1") Integer page,
                                  @RequestParam(defaultValue = "10") Integer size) {
        Page<Region> pageObj = new Page<>(page, size);
        Page<Region> regionPage = regionService.page(pageObj);
        model.addAttribute("regionPage", regionPage);
        return "backstage/region_all";
    }

// 添加获取所有文物的接口
// 修改获取所有文物的接口
@GetMapping("/relics/all")
@ResponseBody
public List<Relics> getAllRelics() {
    return relicsService.list();
}


    // 修改获取可关联的文物列表（排除已关联的）
    @GetMapping("/available/relics")
    @ResponseBody
    public List<Relics> getAvailableRelics(@RequestParam Long regionId) {
        // 查询已关联的文物ID
        QueryWrapper<RegionRelic> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("region_id", regionId);
        List<RegionRelic> regionRelics = regionRelicMapper.selectList(queryWrapper);

        List<Long> relatedRelicIds = regionRelics.stream()
                .map(RegionRelic::getRelicId)
                .collect(Collectors.toList());

        // 查询所有文物并排除已关联的
        QueryWrapper<Relics> relicQueryWrapper = new QueryWrapper<>();
        if (!relatedRelicIds.isEmpty()) {
            relicQueryWrapper.notIn("rid", relatedRelicIds);
        }
        return relicsService.list(relicQueryWrapper);
    }

    // 获取地区列表（API接口）
    @GetMapping("/list")
    @ResponseBody
    public Page<Region> listRegions(@RequestParam(defaultValue = "1") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size) {
        Page<Region> pageObj = new Page<>(page, size);
        return regionService.page(pageObj);
    }

    // 添加地区页面
    @GetMapping("/add")
    public String addRegionPage() {
        return "backstage/region_add";
    }
    // 保存地区
    @PostMapping("/save")
    public String saveRegion(Region region) {
        regionService.save(region);
        return "redirect:/backstage/region/all";
    }

    // 编辑地区页面
    @GetMapping("/edit")
    public String editRegionPage(@RequestParam Long id, Model model) {
        Region region = regionService.getById(id);
        model.addAttribute("region", region);
        return "backstage/region_edit";
    }

    // 更新地区
    @PostMapping("/update")
    public String updateRegion(Region region) {
        regionService.updateById(region);
        return "redirect:/backstage/region/all";
    }

    // 删除地区
    @GetMapping("/delete")
    public String deleteRegion(@RequestParam Long id) {
        regionService.removeById(id);
        return "redirect:/backstage/region/all";
    }

    // 获取所有地区（用于下拉框等）
    @GetMapping("/getAll")
    @ResponseBody
    public List<Region> getAllRegions() {
        return regionService.list();
    }


    // 在 RegionController.java 中添加以下方法
    @Autowired
    private RegionRelicMapper regionRelicMapper;

    // 修改 regionRelicsPage 方法以获取实际的文物数据
    @GetMapping("/relics")
    public String regionRelicsPage(@RequestParam Long id, Model model) {
        Region region = regionService.getById(id);

        // 查询关联的文物
        QueryWrapper<RegionRelic> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("region_id", id);
        List<RegionRelic> regionRelics = regionRelicMapper.selectList(queryWrapper);

        List<Relics> relics = new ArrayList<>();
        if (regionRelics != null && !regionRelics.isEmpty()) {
            // 获取关联的文物ID列表
            List<Long> relicIds = regionRelics.stream()
                    .map(RegionRelic::getRelicId)
                    .collect(Collectors.toList());

            // 查询文物详情
            QueryWrapper<Relics> relicsQueryWrapper = new QueryWrapper<>();
            relicsQueryWrapper.in("rid", relicIds);
            relics = relicsService.list(relicsQueryWrapper);

            // 如果需要，可以在这里加载文物类型信息
            // 但通常应该在 RelicsService 中处理
        }

        model.addAttribute("region", region);
        model.addAttribute("relics", relics);
        return "backstage/region_relics";
    }




    // 添加文物到地区
    @PostMapping("/addrelic")
    @ResponseBody
    public Map<String, Object> addRelicToRegion(@RequestParam Long regionId, @RequestParam Long relicId) {
        Map<String, Object> result = new HashMap<>();
        try {
            RegionRelic regionRelic = new RegionRelic();
            regionRelic.setRegionId(regionId);
            regionRelic.setRelicId(relicId);
            regionRelicMapper.insert(regionRelic);
            result.put("success", true);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

    // 从地区移除文物
    @PostMapping("/removerelic")
    @ResponseBody
    public Map<String, Object> removeRelicFromRegion(@RequestParam Long regionId, @RequestParam Long relicId) {
        Map<String, Object> result = new HashMap<>();
        try {
            QueryWrapper<RegionRelic> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("region_id", regionId).eq("relic_id", relicId);
            regionRelicMapper.delete(queryWrapper);
            result.put("success", true);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", e.getMessage());
        }
        return result;
    }

}
