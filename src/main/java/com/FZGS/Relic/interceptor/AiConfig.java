package com.FZGS.Relic.interceptor;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
/**
 * 配置AI模型
 */
@Configuration
public class AiConfig {

    @Bean
    public ChatLanguageModel chatLanguageModel() {
        return OpenAiChatModel.builder()
                .baseUrl("http://localhost:11434/v1") // Ollama默认地址
                .apiKey("ollama") // Ollama不需要真实API密钥
//                .modelName("llama2") // 本地模型名称
//                .modelName("qwen:4b") // 本地模型名称
                .modelName("gemma:2b")
                .build();
    }
}
