package com.example.cards.common.dto;

import org.springframework.http.HttpStatus;

import java.time.Instant;

public record ErrorResponseDto(
        String apiPath,
        HttpStatus errorCode,
        String errorMessage,
        Instant errorTime) {
}
