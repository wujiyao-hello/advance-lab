package com.learn.advancelab;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AdvanceLabApplicationTests {

	/**
	 * langchain4j入门测试方法(404不通，可能网络问题)
	 */
	@Test
	void contextLoads() {
		OpenAiChatModel model = OpenAiChatModel.builder()
				.baseUrl("https://langchain4j.dev/demo/openai/v1")  // ← http 改成 https
				.apiKey("demo")
				.modelName("gpt-4o-mini")
				.build();
		String whoAreYou = model.chat("who are you");
		System.out.println(whoAreYou);
	}

}
