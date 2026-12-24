package com.learn.advancelab.springai.service.impl;

import com.learn.advancelab.springai.service.MyChatService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Slf4j
public class MyChatServiceImpl implements MyChatService {

    private final ChatClient chatClient;

    public MyChatServiceImpl(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    @Override
    public String chat(String message) {
        return chatClient.prompt().user(message).call().content();
    }

    @Override
    public Flux<String> chatStream(String message) {
        return chatClient.prompt().user(message).stream().content();
    }

}
