package com.learn.advancelab.langchain4j.aiservice;

import dev.langchain4j.service.spring.AiService;

import static dev.langchain4j.service.spring.AiServiceWiringMode.EXPLICIT;

/**
 * 使用assistant代理方式进行会话，并指定chatModel
 */
@AiService(wiringMode = EXPLICIT, chatModel = "deepseekAiChatModel")
public interface Assistant {

    String chat(String message);
}
