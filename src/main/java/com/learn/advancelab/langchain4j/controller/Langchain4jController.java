package com.learn.advancelab.langchain4j.controller;

import com.learn.advancelab.langchain4j.enums.AiModelEnum;
import com.learn.advancelab.langchain4j.llmfactory.LLMFactory;
import com.learn.advancelab.langchain4j.service.LangChain4jService;
import com.learn.advancelab.springai.domain.AiChatRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 普通方式调用Ai
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/langchain4j")
@Slf4j
public class Langchain4jController {

    private final LangChain4jService langChain4jService;
    private final LLMFactory llmFactory;

    @PostMapping("/chat")
    public String chat(String message) {
        return langChain4jService.hello(message);
    }

    @PostMapping("/springboot/chat")
    public String springbootChat(String message) {
        return langChain4jService.springbootChat(message);
    }

    @PostMapping("/factory/chat")
    public String factoryChat(@RequestBody AiChatRequest request) {
        return llmFactory.createLLMModel(request.getModel()).chat(request.getMessage());
    }
}
