package com.example.learning.controller;
import com.example.learning.dto.TimetableDto;
import com.example.learning.service.TimetableService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/timetables")
@RequiredArgsConstructor
public class TimetableRESTController {
    private final TimetableService timetableService;

    @GetMapping("/{id}")
    public ResponseEntity<TimetableDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(timetableService.findById(id));
    }

    @GetMapping("/all")
    public ResponseEntity<Page<TimetableDto>> findAll(Pageable pageable) {
        return ResponseEntity.ok(timetableService.findAll(pageable));
    }

    @PostMapping("/create")
    public ResponseEntity<TimetableDto> create(@RequestBody TimetableDto timetableDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(timetableService.create(timetableDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        timetableService.delete(id);
        return ResponseEntity.ok("Timetable has been deleted");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<TimetableDto> update(@PathVariable Long id, @Valid @RequestBody TimetableDto timetableDto) {
        return ResponseEntity.status(HttpStatus.OK).body(timetableService.update(id, timetableDto));
    }

    @PutMapping("/time/{id}")
    public ResponseEntity<TimetableDto> deleteTime(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(timetableService.deleteTime(id));
    }

    @GetMapping("/group/{id}")
    public ResponseEntity<Set<TimetableDto>> getTimetableForGroup(@PathVariable Long Id) {
        return ResponseEntity.ok(timetableService.getTimetableForGroup(Id));
    }

    @GetMapping("/teacher/{id}")
    public ResponseEntity<Set<TimetableDto>> getTimetableForTeacher(@PathVariable Long Id) {
        return ResponseEntity.ok(timetableService.getTimetableForTeacher(Id));
    }
}