package com.example.learning.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TeacherDto(Long id,
                         @NotBlank(message = "Имя не может быть пустым")
                         @Size(max = 100, message = "Имя не длиннее 100 символов")
                         String firstName,
                         @NotBlank(message = "Фамилия не может быть пустым")
                         @Size(max = 100, message = "Фамилия не длиннее 100 символов")
                         String lastName) {}