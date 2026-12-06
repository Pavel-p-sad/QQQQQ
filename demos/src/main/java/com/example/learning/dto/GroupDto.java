package com.example.learning.dto;

import java.util.Set;

public record GroupDto(Long id, String groupName, Set<Long> studentIds, Set<Long> courseId) {
}
