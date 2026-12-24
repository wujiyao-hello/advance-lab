package com.learn.advancelab.springai.controller;

import com.learn.advancelab.springai.service.MyChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequiredArgsConstructor
@Slf4j
public class MyChatController {

    private final MyChatService myChatService;

    @PostMapping("/chat")
    public String chat(String message) {
        return myChatService.chat(message);
    }

    @PostMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> chatStream(String message) {
        return myChatService.chatStream(message);
    }
}
