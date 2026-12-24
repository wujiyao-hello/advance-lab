package com.learn.advancelab.langchain4j.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 通义千问模型配置（langchain4j {@code OpenAiChatModel}，走业务空间 compatible-mode / OpenAI 协议）。
 *
 * <p>类型安全绑定 {@code langchain.qwen.chat-model.*}，替代易错的 {@code @Value} 字符串 key。</p>
 */
@Data
@ConfigurationProperties(prefix = "langchain.qwen.chat-model")
public class QwenModelProperties {

    private String baseUrl;
    private String apiKey;
    private String modelName;

}
