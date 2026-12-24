package com.learn.advancelab.langchain4j.llmfactory.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OpenAiLLMService implements LLMService {

    private final OpenAiChatModel openAiChatModel;

    public OpenAiLLMService(@Qualifier("deepseekAiChatModel") OpenAiChatModel openAiChatModel) {
        this.openAiChatModel = openAiChatModel;
    }

    @Override
    public String chat(String message) {
        return openAiChatModel.chat(message);
    }

}
