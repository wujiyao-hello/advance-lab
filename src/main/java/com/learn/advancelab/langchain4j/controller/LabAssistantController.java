package com.learn.advancelab.langchain4j.controller;

import com.learn.advancelab.langchain4j.service.LabAssistantService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * assistant接口方式调用AI
 */
@RestController
@RequestMapping("/langchain4j/assistant")
public class LabAssistantController {

    @Resource
    LabAssistantService labAssistantService;

    @PostMapping("/chat")
    public String chat(String message) {
        return labAssistantService.chat(message);
    }
}
