// src/main/java/com/FZGS/Relic/controller/ExhibitionController.java
package com.FZGS.Relic.controller.backstage;
import com.FZGS.Relic.pojo.ExhibitionRelic;
import com.FZGS.Relic.pojo.Relics;
import com.FZGS.Relic.service.ExhibitionRelicService;
import com.FZGS.Relic.service.RelicService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

import com.FZGS.Relic.bean.CustomUserDetails;
import com.FZGS.Relic.pojo.UserExhibitionFavorite;
import com.FZGS.Relic.service.UserExhibitionFavoriteService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.ui.Model;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.FZGS.Relic.pojo.Exhibition;
import com.FZGS.Relic.service.ExhibitionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/backstage/exhibition")
public class ExhibitionController {

    @Autowired
    private ExhibitionService exhibitionService;

    @Autowired
    private UserExhibitionFavoriteService userExhibitionFavoriteService;
@Autowired
private ExhibitionRelicService exhibitionRelicService;
    @Autowired
    private RelicService relicService;

    /**
 * 获取展览关联的文物列表（前端展示用）
 */
/**
 * 获取展览关联的文物列表（前端展示用）
 */

// 在 ExhibitionController.java 中修改 getExhibitionRelicsForDisplay 方法
// 修改 ExhibitionController.java 中的 getExhibitionRelicsForDisplay 方法
// 修改 ExhibitionController.java 中的 getExhibitionRelicsForDisplay 方法
// 在 ExhibitionController.java 中修改 getExhibitionRelicsForDisplay 方法
@GetMapping("/{id}/relics/display")
@ResponseBody
public List<Map<String, Object>> getExhibitionRelicsForDisplay(@PathVariable Long id) {
    List<Map<String, Object>> result = new ArrayList<>();

    QueryWrapper<ExhibitionRelic> queryWrapper = new QueryWrapper<>();
    queryWrapper.eq("exhibition_id", id);
    queryWrapper.orderByAsc("sort_order");

    List<ExhibitionRelic> exhibitionRelics = exhibitionRelicService.list(queryWrapper);

    for (ExhibitionRelic er : exhibitionRelics) {
        Map<String, Object> relicInfo = new HashMap<>();
        // 查询文物详细信息
        Relics relic = relicService.getById(er.getRelicId());
        if (relic != null) {
            relicInfo.put("relicId", relic.getRid());
            relicInfo.put("relicName", relic.getRelicsName());
            relicInfo.put("coverImage", relic.getPImage()); // 现在应该可以正确调用
            relicInfo.put("description", relic.getProductDesc());
        } else {
            relicInfo.put("relicId", er.getRelicId());
            relicInfo.put("relicName", "未知文物");
            relicInfo.put("coverImage", "");
            relicInfo.put("description", "");
        }
        relicInfo.put("sortOrder", er.getSortOrder());
        result.add(relicInfo);
    }

    return result;
}
// 在 ExhibitionController.java 中添加文物详情方法
@GetMapping("/relic/detail/{id}")
public String relicDetail(@PathVariable Integer id, Model model) {
    Relics relic = relicService.getById(id);
    if (relic == null) {
        return "redirect:/exhibition/list";
    }
    model.addAttribute("relic", relic);
    return "backstage/relic_detail";
}



    // 在 ExhibitionController.java 中添加以下方法

/**
 * 展览文物管理页面
 */
// 展览文物管理页面
@GetMapping("/{id}/relics/manage")
public String manageExhibitionRelics(@PathVariable Long id, Model model) {
    Exhibition exhibition = exhibitionService.getById(id);
    if (exhibition == null) {
        return "redirect:/backstage/exhibition/all";
    }
    model.addAttribute("exhibition", exhibition);
    return "backstage/exhibition_relics";
}
/**
 * 获取展览关联的文物列表
 */
@GetMapping("/{id}/relics")
@ResponseBody
public List<Map<String, Object>> getExhibitionRelics(@PathVariable Long id) {
    List<Map<String, Object>> result = new ArrayList<>();

    QueryWrapper<ExhibitionRelic> queryWrapper = new QueryWrapper<>();
    queryWrapper.eq("exhibition_id", id);
    queryWrapper.orderByAsc("sort_order");

    List<ExhibitionRelic> exhibitionRelics = exhibitionRelicService.list(queryWrapper);

    for (ExhibitionRelic er : exhibitionRelics) {
        Map<String, Object> relicInfo = new HashMap<>();
        relicInfo.put("id", er.getId());
        relicInfo.put("exhibitionId", er.getExhibitionId());
        relicInfo.put("relicId", er.getRelicId());
        relicInfo.put("sortOrder", er.getSortOrder());

        // 查询文物详细信息
        Relics relic = relicService.getById(er.getRelicId());
        if (relic != null) {
            relicInfo.put("relicName", relic.getRelicsName());
            relicInfo.put("coverImage", relic.getPImage());
            relicInfo.put("description", relic.getProductDesc());
        } else {
            relicInfo.put("relicName", "未知文物");
            relicInfo.put("coverImage", "");
            relicInfo.put("description", "");
        }

        result.add(relicInfo);
    }

    return result;
}

    /**
 * 获取可添加到展览的文物列表
 */
@GetMapping("/{id}/available-relics")
@ResponseBody
public List<Map<String, Object>> getAvailableRelics(@PathVariable Long id) {
    List<Map<String, Object>> result = new ArrayList<>();

    // 查询所有文物
    List<Relics> allRelics = relicService.list();

    // 查询已关联到该展览的文物ID
    QueryWrapper<ExhibitionRelic> queryWrapper = new QueryWrapper<>();
    queryWrapper.eq("exhibition_id", id);
    List<ExhibitionRelic> existingRelics = exhibitionRelicService.list(queryWrapper);
    Set<Long> existingRelicIds = existingRelics.stream()
            .map(ExhibitionRelic::getRelicId)
            .collect(Collectors.toSet());

    // 过滤出未关联的文物
    for (Relics relic : allRelics) {
        // 确保文物ID是Long类型进行比较
        if (!existingRelicIds.contains(relic.getRid().longValue())) {
            Map<String, Object> relicInfo = new HashMap<>();
            relicInfo.put("id", relic.getRid());
            relicInfo.put("name", relic.getRelicsName()); // 文物名称
            relicInfo.put("coverImage", relic.getPImage());
            relicInfo.put("description", relic.getProductDesc());
            result.add(relicInfo);
        }
    }

    return result;
}

/**
 * 添加文物到展览
 */
@PostMapping("/{id}/relics")
@ResponseBody
public Map<String, Object> addRelicToExhibition(@PathVariable Long id,
                                               @RequestBody Map<String, Object> params) {
    Map<String, Object> result = new HashMap<>();

    try {
        Long relicId = Long.valueOf(params.get("relicId").toString());
        Integer sortOrder = Integer.valueOf(params.getOrDefault("sortOrder", 0).toString());

        // 检查是否已关联
        QueryWrapper<ExhibitionRelic> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("exhibition_id", id).eq("relic_id", relicId);

        if (exhibitionRelicService.count(queryWrapper) > 0) {
            result.put("success", false);
            result.put("message", "该文物已关联到此展览");
            return result;
        }

        // 添加关联
        ExhibitionRelic exhibitionRelic = new ExhibitionRelic();
        exhibitionRelic.setExhibitionId(id);
        exhibitionRelic.setRelicId(relicId);
        exhibitionRelic.setSortOrder(sortOrder);

        boolean saved = exhibitionRelicService.save(exhibitionRelic);

        if (saved) {
            result.put("success", true);
            result.put("message", "添加成功");
        } else {
            result.put("success", false);
            result.put("message", "添加失败");
        }
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "添加失败：" + e.getMessage());
    }

    return result;
}

/**
 * 从展览中移除文物
 */
@DeleteMapping("/relics/{id}")
@ResponseBody
public Map<String, Object> removeRelicFromExhibition(@PathVariable Long id) {
    Map<String, Object> result = new HashMap<>();

    try {
        boolean removed = exhibitionRelicService.removeById(id);

        if (removed) {
            result.put("success", true);
            result.put("message", "移除成功");
        } else {
            result.put("success", false);
            result.put("message", "移除失败");
        }
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "移除失败：" + e.getMessage());
    }

    return result;
}

/**
 * 更新文物排序
 */
@PutMapping("/relics/{id}/sort")
@ResponseBody
public Map<String, Object> updateRelicSortOrder(@PathVariable Long id,
                                               @RequestBody Map<String, Object> params) {
    Map<String, Object> result = new HashMap<>();

    try {
        Integer sortOrder = Integer.valueOf(params.get("sortOrder").toString());

        ExhibitionRelic exhibitionRelic = exhibitionRelicService.getById(id);
        if (exhibitionRelic != null) {
            exhibitionRelic.setSortOrder(sortOrder);
            boolean updated = exhibitionRelicService.updateById(exhibitionRelic);

            if (updated) {
                result.put("success", true);
                result.put("message", "更新成功");
            } else {
                result.put("success", false);
                result.put("message", "更新失败");
            }
        } else {
            result.put("success", false);
            result.put("message", "未找到关联记录");
        }
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "更新失败：" + e.getMessage());
    }

    return result;
}



    // 展览列表页面
    @GetMapping("/all")
    public String listExhibitionsPage(Model model,
                                      @RequestParam(defaultValue = "1") Integer page,
                                      @RequestParam(defaultValue = "10") Integer size) {
        Page<Exhibition> pageObj = new Page<>(page, size);
        Page<Exhibition> exhibitionPage = exhibitionService.page(pageObj);
        model.addAttribute("exhibitionPage", exhibitionPage);
        return "backstage/exhibition_all";
    }

    // 添加展览页面
    @GetMapping("/add")
    public String addExhibitionPage() {
        return "backstage/exhibition_add";
    }

    // 编辑展览页面
    @GetMapping("/edit")
    public String editExhibitionPage(@RequestParam Long id, Model model) {
        Exhibition exhibition = exhibitionService.getById(id);
        model.addAttribute("exhibition", exhibition);
        return "backstage/exhibition_edit";
    }

    // 保存展览
    @PostMapping("/save")
    public String saveExhibition(Exhibition exhibition) {
        exhibitionService.save(exhibition);
        return "redirect:/backstage/exhibition/all";
    }

    // 更新展览
    @PostMapping("/update")
    public String updateExhibition(Exhibition exhibition) {
        exhibitionService.updateById(exhibition);
        return "redirect:/backstage/exhibition/all";
    }

    // 删除展览
    @GetMapping("/delete")
    public String deleteExhibition(@RequestParam Long id) {
        exhibitionService.removeById(id);
        return "redirect:/backstage/exhibition/all";
    }

    // 发布展览
    @GetMapping("/publish/{id}")
    public String publishExhibition(@PathVariable Long id) {
        Exhibition exhibition = exhibitionService.getById(id);
        if (exhibition != null) {
            exhibition.setStatus(1); // 发布状态
            exhibitionService.updateById(exhibition);
        }
        return "redirect:/backstage/exhibition/all";
    }

    // 下架展览
    @GetMapping("/unpublish/{id}")
    public String unpublishExhibition(@PathVariable Long id) {
        Exhibition exhibition = exhibitionService.getById(id);
        if (exhibition != null) {
            exhibition.setStatus(2); // 下架状态
            exhibitionService.updateById(exhibition);
        }
        return "redirect:/backstage/exhibition/all";
    }

    // 推荐展览
    @GetMapping("/recommend/{id}")
    public String recommendExhibition(@PathVariable Long id, @RequestParam Integer isRecommended) {
        Exhibition exhibition = exhibitionService.getById(id);
        if (exhibition != null) {
            exhibition.setIsRecommended(isRecommended);
            exhibitionService.updateById(exhibition);
        }
        return "redirect:/backstage/exhibition/all";
    }



    // 获取推荐展览
    @GetMapping("/recommended")
    public Page<Exhibition> getRecommendedExhibitions(@RequestParam(defaultValue = "1") Integer page,
                                                      @RequestParam(defaultValue = "10") Integer size) {
        Page<Exhibition> pageObj = new Page<>(page, size);
        QueryWrapper<Exhibition> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("is_recommended", 1)
                .eq("status", 1)
                .orderByDesc("create_time");
        return exhibitionService.page(pageObj, queryWrapper);
    }

    // 根据ID获取展览详情
    @GetMapping("/{id}")
    public Exhibition getExhibitionById(@PathVariable Long id) {
        return exhibitionService.getById(id);
    }

    // 添加展览
    @PostMapping("/add")
    public boolean addExhibition(@RequestBody Exhibition exhibition) {
        return exhibitionService.save(exhibition);
    }

    // 展览详情页面 - 增加浏览次数更新
// 展览详情页面 - 增加浏览次数更新和相关文物展示
// 展览详情页面 - 增加浏览次数更新和相关文物展示
@GetMapping("/detail/{id}")
public String exhibitionDetail(@PathVariable Long id, Model model) {
    Exhibition exhibition = exhibitionService.getById(id);
    if (exhibition == null || exhibition.getStatus() != 1) {
        return "redirect:/exhibition/list";
    }

    // 增加浏览次数
    exhibition.setViewCount(exhibition.getViewCount() == null ? 1 : exhibition.getViewCount() + 1);
    exhibitionService.updateById(exhibition);

    // 获取相关文物（调用私有方法）
    List<Map<String, Object>> relatedRelics = getExhibitionRelicsForDisplayInternal(id);
    model.addAttribute("exhibition", exhibition);
    model.addAttribute("relatedRelics", relatedRelics);
    return "backstage/exhibition_detail";
}

// 私有方法：获取展览关联的文物列表（内部使用）
private List<Map<String, Object>> getExhibitionRelicsForDisplayInternal(Long id) {
    List<Map<String, Object>> result = new ArrayList<>();

    QueryWrapper<ExhibitionRelic> queryWrapper = new QueryWrapper<>();
    queryWrapper.eq("exhibition_id", id);
    queryWrapper.orderByAsc("sort_order");

    List<ExhibitionRelic> exhibitionRelics = exhibitionRelicService.list(queryWrapper);

    for (ExhibitionRelic er : exhibitionRelics) {
        Map<String, Object> relicInfo = new HashMap<>();
        // 查询文物详细信息
        Relics relic = relicService.getById(er.getRelicId());
        if (relic != null) {
            relicInfo.put("relicId", relic.getRid());
            relicInfo.put("relicName", relic.getRelicsName());
            relicInfo.put("coverImage", relic.getPImage());
            relicInfo.put("description", relic.getProductDesc());
        } else {
            relicInfo.put("relicId", er.getRelicId());
            relicInfo.put("relicName", "未知文物");
            relicInfo.put("coverImage", "");
            relicInfo.put("description", "");
        }
        relicInfo.put("sortOrder", er.getSortOrder());
        result.add(relicInfo);
    }

    return result;
}




    // 展览浏览页面（前端用户访问）
    @GetMapping("/list")
    public String listExhibitionsFrontend(Model model,
                                          @RequestParam(defaultValue = "1") Integer page,
                                          @RequestParam(defaultValue = "10") Integer size) {
        Page<Exhibition> pageObj = new Page<>(page, size);
        QueryWrapper<Exhibition> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1) // 只显示已发布的展览
                .orderByDesc("is_recommended")
                .orderByDesc("create_time");
        Page<Exhibition> exhibitionPage = exhibitionService.page(pageObj, queryWrapper);
        model.addAttribute("exhibitionPage", exhibitionPage);
        // 注意：这里应该返回 frontend 目录下的模板
        return "backstage/exhibition_list";
    }


// 修改 userFavorites 方法
    // 修改 ExhibitionController.java 中的 userFavorites 方法
@GetMapping("/favorites")
public String userFavorites(Model model,
                            @RequestParam(defaultValue = "1") Integer page,
                            @RequestParam(defaultValue = "10") Integer size,
                            @AuthenticationPrincipal CustomUserDetails userDetails) {
    System.out.println("UserDetails: " + userDetails);

    try {
        // 检查用户认证信息
        if (userDetails == null) {
            System.out.println("User not authenticated");
            return "redirect:/backstage/admin_login";
        }

        // 获取当前用户ID
        Long userId = userDetails.getId();
        System.out.println("UserID: " + userId);

        if (userId == null) {
            System.out.println("User ID is null");
            return "redirect:/backstage/admin_login";
        }

        // 创建分页对象
        Page<Exhibition> pageObj = new Page<>(page, size);

        // 查询用户收藏的展览
        Page<Exhibition> exhibitionPage = exhibitionService.getUserFavoriteExhibitions(userId, pageObj);

        System.out.println("Found " + exhibitionPage.getTotal() + " favorite exhibitions");

        model.addAttribute("exhibitionPage", exhibitionPage);
        return "backstage/exhibition_favorites";
    } catch (Exception e) {
        e.printStackTrace();
        // 出现异常时返回空列表
        Page<Exhibition> emptyPage = new Page<>(page, size);
        emptyPage.setRecords(new ArrayList<>());
        emptyPage.setTotal(0L);
        model.addAttribute("exhibitionPage", emptyPage);
        return "backstage/exhibition_favorites";
    }
}



    // 修改 favoriteExhibition 方法
@PostMapping("/favorite/{id}")
@ResponseBody
public Map<String, Object> favoriteExhibition(@PathVariable Long id,
                                              HttpServletRequest request,
                                              @AuthenticationPrincipal CustomUserDetails userDetails) {
    Map<String, Object> result = new HashMap<>();

    try {
        // 详细检查用户认证信息
        if (userDetails == null) {
            result.put("success", false);
            result.put("message", "用户未登录: userDetails is null");
            return result;
        }

        // 获取当前用户ID
        Long userId = userDetails.getId();
        if (userId == null) {
            result.put("success", false);
            result.put("message", "无法获取用户ID: userId is null");
            return result;
        }

        // 检查是否已收藏
        QueryWrapper<UserExhibitionFavorite> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId).eq("exhibition_id", id);

        if (userExhibitionFavoriteService.count(queryWrapper) > 0) {
            result.put("success", false);
            result.put("message", "已收藏该展览");
            return result;
        }

        // 添加收藏记录
        UserExhibitionFavorite favorite = new UserExhibitionFavorite();
        favorite.setUserId(userId);
        favorite.setExhibitionId(id);
        boolean saved = userExhibitionFavoriteService.save(favorite);

        if (saved) {
            result.put("success", true);
            result.put("message", "收藏成功");
        } else {
            result.put("success", false);
            result.put("message", "收藏失败：保存记录失败");
        }
    } catch (Exception e) {
        result.put("success", false);
        result.put("message", "收藏失败：" + e.getMessage());
        e.printStackTrace();
    }
    return result;
}



    // 修改 unfavoriteExhibition 方法
    @PostMapping("/unfavorite/{id}")
    @ResponseBody
    public Map<String, Object> unfavoriteExhibition(@PathVariable Long id,
                                                    HttpServletRequest request,
                                                    @AuthenticationPrincipal CustomUserDetails userDetails) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 获取当前用户ID
            Long userId = userDetails.getId();

            // 删除收藏记录
            QueryWrapper<UserExhibitionFavorite> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", userId).eq("exhibition_id", id);
            boolean removed = userExhibitionFavoriteService.remove(queryWrapper);

            if (removed) {
                result.put("success", true);
                result.put("message", "取消收藏成功");
            } else {
                result.put("success", false);
                result.put("message", "未找到收藏记录");
            }
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "取消收藏失败：" + e.getMessage());
        }
        return result;
    }

    // 修改 checkFavorite 方法
    @GetMapping("/checkfavorite/{id}")
    @ResponseBody
    public Map<String, Object> checkFavorite(@PathVariable Long id,
                                             @AuthenticationPrincipal CustomUserDetails userDetails) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 获取当前用户ID
            Long userId = userDetails.getId();

            QueryWrapper<UserExhibitionFavorite> queryWrapper = new QueryWrapper<>();
            queryWrapper.eq("user_id", userId).eq("exhibition_id", id);

            boolean isFavorite = userExhibitionFavoriteService.count(queryWrapper) > 0;
            result.put("favorite", isFavorite);
            result.put("success", true);
        } catch (Exception e) {
            result.put("success", false);
            result.put("message", "检查收藏状态失败：" + e.getMessage());
        }
        return result;
    }

private Page<Exhibition> getUserFavoriteExhibitions(Long userId, Page<Exhibition> page) {
    // 这里需要实现真实的联表查询逻辑
    // 可以通过以下方式之一实现：

    // 方式1: 使用自定义SQL查询（推荐）
    // 在 ExhibitionMapper 中添加自定义方法

    // 方式2: 先查询收藏记录，再查询对应的展览
    QueryWrapper<UserExhibitionFavorite> favoriteQuery = new QueryWrapper<>();
    favoriteQuery.eq("user_id", userId);

    List<UserExhibitionFavorite> favorites = userExhibitionFavoriteService.list(favoriteQuery);
    if (favorites.isEmpty()) {
        page.setRecords(new ArrayList<>());
        page.setTotal(0L);
        return page;
    }

    // 获取收藏的展览ID列表
    List<Long> exhibitionIds = favorites.stream()
            .map(UserExhibitionFavorite::getExhibitionId)
            .collect(Collectors.toList());

    // 查询对应的展览信息
    QueryWrapper<Exhibition> exhibitionQuery = new QueryWrapper<>();
    exhibitionQuery.in("id", exhibitionIds);
    exhibitionQuery.eq("status", 1); // 只查询已发布的展览

    List<Exhibition> exhibitions = exhibitionService.list(exhibitionQuery);

    // 设置分页信息
    page.setRecords(exhibitions);
    page.setTotal(exhibitions.size());

    return page;
}



}
