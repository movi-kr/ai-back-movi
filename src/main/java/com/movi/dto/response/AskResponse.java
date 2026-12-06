package com.movi.dto.response;

/** 앱에는 모델의 실행 통계 없이 답변 텍스트만 전달한다. */
public record AskResponse(String answer) {}
