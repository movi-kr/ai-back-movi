package com.movi.service;

import com.movi.client.ollama.OllamaClient;
import com.movi.dto.request.AskRequest;
import com.movi.dto.response.AskResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiService {
    private final OllamaClient ollamaClient;

    public AskResponse ask(AskRequest request) {
        // 빈 질문은 모델에 전송하기 전에 거른다.
        if (request == null || request.question() == null || request.question().isBlank()) {
            throw new IllegalArgumentException("질문을 입력해 주세요.");
        }
        return new AskResponse(ollamaClient.chat(request.question()));
    }
}
