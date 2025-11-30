package com.FZGS.Relic.controller.backstage;


import com.FZGS.Relic.service.AiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // 修正导入
import org.springframework.web.bind.annotation.*;

import java.util.Map;
/**
 * AI控制器
 */
@Controller
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    /**
     * 构造函数
     * @param aiService
     */
    public AiController(AiService aiService) {
        this.aiService = aiService;
    }
    /**
     * 跳转到AI聊天页面
     * @param model
     * @return
     */
    @GetMapping("/chat")
    public String chatPage(Model model) { // 使用正确的Model类型
        return "/backstage/ai-chat";
    }
    /**
     * 处理AI问题
     * @param question
     * @return
     */
    @PostMapping("/ask")
    @ResponseBody
    public Map<String, String> askQuestion(@RequestParam String question) {
        String answer = aiService.askQuestion(question);
        return Map.of("answer", answer);
    }
}
