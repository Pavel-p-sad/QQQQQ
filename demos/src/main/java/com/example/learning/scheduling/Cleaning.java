package com.example.learning.scheduling;
import com.example.learning.repository.TimetableRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class Cleaning {
    private final TimetableRepository timetableRepository;

    @Scheduled(cron = "${app.cleaning.cron}")
    @Transactional
    public void clean() {
        LocalDateTime oneAgo = LocalDateTime.now().minusYears(1);
        timetableRepository.deleteByEndTimeBefore(oneAgo);
        log.info("Cleaning started");
    }
}