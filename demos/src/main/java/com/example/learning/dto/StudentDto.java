package com.example.learning.dto;
import java.util.Set;

public record StudentDto(Long id, String firstName, String lastName, Set<Long> groupsIds) {
}
