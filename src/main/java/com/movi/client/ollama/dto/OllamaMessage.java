package com.movi.client.ollama.dto;

/** Ollama는 질문과 답변에 같은 형식을 쓰고 role로 발화자를 구분한다. */
public record OllamaMessage(String role, String content) {}
