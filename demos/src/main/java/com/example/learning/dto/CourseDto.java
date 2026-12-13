package com.example.learning.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.Set;

public record CourseDto(Long id,
                        @NotBlank(message = "Имя не может быть пустым")
                        @Size(max = 100, message = "Имя не длиннее 100 символов")
                        String name,
                        @NotBlank(message = "Описание не может быть пустым")
                        @Size(max = 1000, message = "Описание не длиннее 1000 символов")
                        String descriptions,
                        Long teacherId,
                        Set<Long> groupId) {}