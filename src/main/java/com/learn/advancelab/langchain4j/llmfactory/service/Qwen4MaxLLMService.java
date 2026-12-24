package com.learn.advancelab.langchain4j.llmfactory.service;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class Qwen4MaxLLMService implements LLMService {

    private final OpenAiChatModel qwenChatModel;

    public Qwen4MaxLLMService(@Qualifier("qwenChatModel") OpenAiChatModel qwenChatModel) {
        this.qwenChatModel = qwenChatModel;
    }

    @Override
    public String chat(String message) {
        return qwenChatModel.chat(message);
    }
}
