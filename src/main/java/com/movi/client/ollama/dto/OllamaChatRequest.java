package com.movi.client.ollama.dto;

import java.util.List;

/** Ollama의 /api/chat에 전달하는 요청 본문. */
public record OllamaChatRequest(String model, List<OllamaMessage> messages, boolean stream) {}
