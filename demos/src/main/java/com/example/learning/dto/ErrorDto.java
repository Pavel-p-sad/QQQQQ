package com.example.learning.dto;
import java.time.LocalDateTime;

public record ErrorDto(
    int status,
    String message,
    LocalDateTime timestamp) {
}
