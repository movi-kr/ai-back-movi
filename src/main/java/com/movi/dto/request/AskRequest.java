package com.movi.dto.request;

/** 앱은 질문을 보내고, 사용할 모델은 서버 설정에서 선택한다. */
public record AskRequest(String question) {}
