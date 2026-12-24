package com.learn.advancelab.langchain4j.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * DeepSeek 模型配置（langchain4j {@code OpenAiChatModel}，OpenAI 协议）。
 *
 * <p>类型安全绑定 {@code langchain.deepseek.chat-model.*}，替代易错的 {@code @Value} 字符串 key。</p>
 */
@Data
@ConfigurationProperties(prefix = "langchain.deepseek.chat-model")
public class DeepseekModelProperties {

    private String baseUrl;
    private String apiKey;
    private String modelName;
    private Double temperature;
    private Integer maxTokens;
    private String reasoningEffort;
    private boolean logRequests;
    private boolean logResponses;

}
