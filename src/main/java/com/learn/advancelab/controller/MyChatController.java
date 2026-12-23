package com.learn.advancelab.controller;

import com.learn.advancelab.service.MyChatService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@Slf4j
public class MyChatController {

    private final MyChatService myChatService;

    @PostMapping("/chat")
    public String chat(String message) {
        return myChatService.chat(message);
    }
}
