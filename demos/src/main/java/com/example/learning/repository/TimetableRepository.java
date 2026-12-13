package com.example.learning.repository;
import com.example.learning.entity.Timetable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface TimetableRepository extends JpaRepository<Timetable, Long> {
    void deleteByEndTimeBefore(LocalDateTime date);
}