package com.movi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {"ollama.base-url=http://127.0.0.1", "ollama.model=test-model"})
class AiBackMoviApplicationTests {

	@Test
	void contextLoads() {
	}

}
