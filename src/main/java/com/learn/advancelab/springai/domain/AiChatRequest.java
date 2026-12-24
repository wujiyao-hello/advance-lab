package com.learn.advancelab.springai.domain;

import com.learn.advancelab.langchain4j.enums.AiModelEnum;
import lombok.Data;

@Data
public class AiChatRequest {
    private String message;
    private AiModelEnum model;
}
