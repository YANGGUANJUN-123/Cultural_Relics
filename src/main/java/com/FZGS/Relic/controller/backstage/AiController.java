package com.FZGS.Relic.controller.backstage;


import com.FZGS.Relic.service.AiService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // 修正导入
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/ai")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/chat")
    public String chatPage(Model model) { // 使用正确的Model类型
        return "/backstage/ai-chat";
    }

    @PostMapping("/ask")
    @ResponseBody
    public Map<String, String> askQuestion(@RequestParam String question) {
        String answer = aiService.askQuestion(question);
        return Map.of("answer", answer);
    }
}
