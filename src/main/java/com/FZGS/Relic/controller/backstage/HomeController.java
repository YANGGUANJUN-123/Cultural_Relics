// HomeController.java
package com.FZGS.Relic.controller.backstage;

import com.FZGS.Relic.service.*;
import com.FZGS.Relic.pojo.Admin;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
/**
 * @Description: 后台主页控制器
 */
@Controller
@RequestMapping("/backstage")
public class HomeController {

    @Autowired
    private RelicService relicService;

    @Autowired
    private RegionService regionService;

    @Autowired
    private ExhibitionService exhibitionService;

    @Autowired
    private AdminService adminService;

    @GetMapping("/index")
    public String index(Model model) {
        // 确保这里的逻辑正确执行
        System.out.println("Loading index page..."); // 添加日志确认方法被调用

        // 获取文物总数
        long relicCount = relicService.count();

        // 获取地区总数
        long regionCount = regionService.count();

        // 获取展览总数
        long exhibitionCount = exhibitionService.count();

        // 获取管理员总数（通过查询所有记录然后获取大小）
        List<Admin> admins = adminService.list();
        long userCount = admins != null ? admins.size() : 0;

        // 将统计数据添加到模型中
        model.addAttribute("relicCount", relicCount);
        model.addAttribute("regionCount", regionCount);
        model.addAttribute("exhibitionCount", exhibitionCount);
        model.addAttribute("userCount", userCount);

        return "backstage/index";
    }
}
