package com.learn.advancelab.service.impl;

import com.learn.advancelab.service.MyChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class MyChatServiceImpl implements MyChatService {

    private final ChatClient chatClient;

    public MyChatServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String message) {
        return chatClient.prompt().user(message).call().content();
    }

}
