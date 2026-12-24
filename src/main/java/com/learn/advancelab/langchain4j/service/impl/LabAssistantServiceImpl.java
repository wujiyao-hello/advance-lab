package com.learn.advancelab.langchain4j.service.impl;

import com.learn.advancelab.langchain4j.aiservice.Assistant;
import com.learn.advancelab.langchain4j.service.LabAssistantService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * assistant方式调用AI
 */
@Service
public class LabAssistantServiceImpl implements LabAssistantService {

    @Resource
    private Assistant Assistant;

    @Override
    public String chat(String message) {
        return Assistant.chat(message);
    }
}
