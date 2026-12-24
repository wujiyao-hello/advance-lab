package com.learn.advancelab.langchain4j.config;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * langchain4j 多模型配置。
 *
 * <p>采用 {@code @ConfigurationProperties} 类型安全绑定，避免手写 {@code @Value} 字符串 key 出错。
 * 这里定义两个 langchain4j 的 {@link OpenAiChatModel} Bean（同类型），注入处必须用
 * {@code @Qualifier} 按 Bean 名区分：</p>
 * <ul>
 *   <li>{@code myOpenAiChatModel}：DeepSeek，OpenAI 协议。</li>
 *   <li>{@code qwenChatModel}：通义千问，走业务空间 compatible-mode（OpenAI 协议）端点。</li>
 * </ul>
 *
 * <p>命名与冲突说明：Bean 名不要使用 Spring AI 自动配置占用的 {@code openAiChatModel}；
 * langchain4j 与 dashscope 的自动配置已在 application.yaml 中排除，避免同名 / 同类型 Bean 冲突。</p>
 *
 * <p>协议说明：业务空间专属端点仅提供 compatible-mode（OpenAI 协议），因此千问也用
 * {@link OpenAiChatModel} 访问；{@code QwenChatModel} 是 DashScope 原生协议客户端，只能配原生
 * {@code /api/v1} 端点，而业务空间不提供原生端点，故此处不使用 {@code QwenChatModel}。</p>
 */
@Configuration
@EnableConfigurationProperties({DeepseekModelProperties.class, QwenModelProperties.class})
public class Langchain4jModelConfig {

    /**
     * DeepSeek 模型（OpenAI 协议）。
     */
    @Bean("deepseekAiChatModel")
    public OpenAiChatModel deepseekChatModel(DeepseekModelProperties p) {
        return OpenAiChatModel.builder()
                .baseUrl(p.getBaseUrl())
                .apiKey(p.getApiKey())
                .modelName(p.getModelName())
                .temperature(p.getTemperature())
                .maxTokens(p.getMaxTokens())
                .reasoningEffort(p.getReasoningEffort())
                .logRequests(p.isLogRequests())
                .logResponses(p.isLogResponses())
                .build();
    }

    /**
     * 通义千问模型（业务空间 compatible-mode 端点，OpenAI 协议）。
     */
    @Bean("qwenChatModel")
    public OpenAiChatModel qwenChatModel(QwenModelProperties p) {
        return OpenAiChatModel.builder()
                .baseUrl(p.getBaseUrl())
                .apiKey(p.getApiKey())
                .modelName(p.getModelName())
                .build();
    }

}
