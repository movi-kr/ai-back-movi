package com.movi.client.ollama.dto;

/** Ollama 응답 중 실제 답변이 담긴 message를 읽는다. */
public record OllamaChatResponse(OllamaMessage message) {}
