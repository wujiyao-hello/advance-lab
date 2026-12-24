package com.learn.advancelab.langchain4j.llmfactory;

import com.learn.advancelab.langchain4j.enums.AiModelEnum;
import com.learn.advancelab.langchain4j.llmfactory.service.LLMService;
import com.learn.advancelab.langchain4j.llmfactory.service.OpenAiLLMService;
import com.learn.advancelab.langchain4j.llmfactory.service.Qwen4MaxLLMService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LLMFactory {

    private final OpenAiLLMService openAiLLMService;
    private final Qwen4MaxLLMService qwen4MaxLLMService;

    public LLMService createLLMModel(AiModelEnum model) {
        return switch (model) {
            case DEEPSEEK -> this.openAiLLMService;
            case QWEN -> this.qwen4MaxLLMService;
        };
    }
}
