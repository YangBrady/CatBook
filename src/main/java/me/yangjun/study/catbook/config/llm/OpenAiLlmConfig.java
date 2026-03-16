package me.yangjun.study.catbook.config.llm;

import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;
import dev.langchain4j.model.openai.OpenAiStreamingChatModel;
import me.yangjun.study.catbook.config.llm.listener.MyChatModelListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;
import java.util.List;

@Configuration
public class OpenAiLlmConfig {
    @Value("${me.open-ai.chat-model.api-key}")
    private String chatApiKey;
    @Value("${me.open-ai.chat-model.base-url}")
    private String chatBaseUrl;
    @Value("${me.open-ai.chat-model.model-name}")
    private String chatModelName;

    // 聊天模型
    @Bean
    public OpenAiChatModel chatModel() {
        return OpenAiChatModel.builder()
                .apiKey(chatApiKey)
                .baseUrl(chatBaseUrl)
                .modelName(chatModelName)
                // 不需要显示设置，当返回一个POJO的时候会自动设置
                // .supportedCapabilities(Capability.RESPONSE_FORMAT_JSON_SCHEMA)
                .logRequests(true)
                .logResponses(true)
                // 连接超时时间和读超时时间
                .timeout(Duration.ofMinutes(3))
                // 配置监听，如果模型不支持 logRequests 就可以用监听实现
                .listeners(List.of(new MyChatModelListener()))
                // 重试次数
                // .maxRetries(2)
                .build();
    }
}
