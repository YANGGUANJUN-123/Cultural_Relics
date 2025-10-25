    package com.FZGS.Relic.service;

    import dev.langchain4j.model.chat.ChatLanguageModel;
    import org.springframework.stereotype.Service;
/**
 * 语言模型服务类
 */
    @Service
    public class AiService {

        private final ChatLanguageModel chatLanguageModel;

        public AiService(ChatLanguageModel chatLanguageModel) {
            this.chatLanguageModel = chatLanguageModel;
        }

        public String askQuestion(String question) {
            String prompt = "请用简体中文回答，不要使用其他语言：" + question;
            try {
                return chatLanguageModel.generate(prompt);
            } catch (Exception e) {
                return "处理问题时发生错误: " + e.getMessage();
            }
        }
    }
