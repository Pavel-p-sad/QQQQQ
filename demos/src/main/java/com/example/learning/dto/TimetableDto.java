package com.example.learning.dto;
import java.time.LocalDateTime;
public record TimetableDto(
        Long id,
        Long groupId,
        Long teacherId,
        Long courseId,
        LocalDateTime startTime,
        LocalDateTime endTime
) {}