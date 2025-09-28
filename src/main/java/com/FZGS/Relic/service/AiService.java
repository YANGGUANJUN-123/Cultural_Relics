    package com.FZGS.Relic.service;

    import dev.langchain4j.model.chat.ChatLanguageModel;
    import org.springframework.stereotype.Service;

    @Service
    public class AiService {

        private final ChatLanguageModel chatLanguageModel;

        public AiService(ChatLanguageModel chatLanguageModel) {
            this.chatLanguageModel = chatLanguageModel;
        }

        public String askQuestion(String question) {
            try {
                return chatLanguageModel.generate(question);
            } catch (Exception e) {
                return "处理问题时发生错误: " + e.getMessage();
            }
        }
    }
