package com.movi.client.ollama;

import com.movi.client.ollama.dto.OllamaChatRequest;
import com.movi.client.ollama.dto.OllamaChatResponse;
import com.movi.client.ollama.dto.OllamaMessage;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

@Component
public class OllamaClient {
    private final RestClient client;
    private final String model;

    public OllamaClient(@Value("${ollama.base-url}") String baseUrl,
                        @Value("${ollama.model}") String model) {
        this.client = RestClient.create(baseUrl);
        this.model = model;
    }

    public String chat(String question) {
        var message = new OllamaMessage("user", question);
        // 답변 전체를 하나의 JSON으로 받아야 하므로 스트리밍을 끈다.
        var request = new OllamaChatRequest(model, List.of(message), false);
        var response = client.post()
                .uri("/api/chat")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .retrieve()
                .body(OllamaChatResponse.class);

        if (response == null || response.message() == null
                || response.message().content() == null || response.message().content().isBlank()) {
            throw new RestClientException("Ollama 응답에 답변 내용이 없습니다.");
        }
        return response.message().content();
    }
}
