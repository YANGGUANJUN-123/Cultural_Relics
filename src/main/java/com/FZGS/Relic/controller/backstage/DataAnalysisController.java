package com.FZGS.Relic.controller.backstage;

import com.FZGS.Relic.service.DataAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;
/**
 * @Description: 数据分析控制器
 */
@Controller
@RequestMapping("/backstage/analysis")
public class DataAnalysisController {

    @Autowired
    private DataAnalysisService dataAnalysisService;

    /**
     * 跳转到文物数据分析页面
     */
    @GetMapping("/data")
    public String dataAnalysis(Model model) {
        // 获取统计数据
        Map<String, Integer> typeDistribution = dataAnalysisService.getRelicsTypeDistribution();
        Map<String, Integer> yearDistribution = dataAnalysisService.getRelicsYearDistribution();

        // 添加到模型中
        model.addAttribute("typeDistribution", typeDistribution);
        model.addAttribute("yearDistribution", yearDistribution);

        return "backstage/data_analysis";
    }
}
