package com.example.learning.dto;
import java.util.Set;

public record CourseDto(Long id, String name, String descriptions, Long teacherId, Set<Long> groupId) {}
