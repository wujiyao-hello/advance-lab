package com.learn.advancelab.springai.service;

import reactor.core.publisher.Flux;

public interface MyChatService {

    String chat(String message);

    Flux<String> chatStream(String message);
}
