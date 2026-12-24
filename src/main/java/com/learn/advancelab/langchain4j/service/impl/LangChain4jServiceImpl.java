package com.learn.advancelab.langchain4j.service.impl;

import com.learn.advancelab.langchain4j.config.DeepseekModelProperties;
import com.learn.advancelab.langchain4j.service.LangChain4jService;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class LangChain4jServiceImpl implements LangChain4jService {

    private final OpenAiChatModel openAiChatModel;

    @Resource
    private DeepseekModelProperties deepseekModelProperties;

    public LangChain4jServiceImpl(@Qualifier("qwenChatModel") OpenAiChatModel qwenChatModel) {
        this.openAiChatModel = qwenChatModel;
    }

    public String hello(String message) {
        ChatModel model = OpenAiChatModel.builder()
                .baseUrl(deepseekModelProperties.getBaseUrl())
                .apiKey(deepseekModelProperties.getApiKey())
                .modelName(deepseekModelProperties.getModelName())
                .reasoningEffort("none")
                .build();
        log.info("Calling OpenAI API with message: {}", message);
        return model.chat(message);
    }

    @Override
    public String springbootChat(String message) {
        // langchain4j：通过业务空间 compatible-mode（OpenAI 协议）调用千问
        return openAiChatModel.chat(message);
    }

}
