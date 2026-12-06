package com.example.learning.controller;
import com.example.learning.dto.CourseDto;
import com.example.learning.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseRESTController {
    private final CourseService courseService;

    @GetMapping("/all")
    public ResponseEntity<Page<CourseDto>> findAll(Pageable pageable) {
        return ResponseEntity.ok(courseService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.findById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<CourseDto> create(@Valid @RequestBody CourseDto courseDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(courseDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.ok("Course has been deleted");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CourseDto> update( @PathVariable Long id, @Valid @RequestBody CourseDto courseDto) {
        return ResponseEntity.status(HttpStatus.OK).body(courseService.update(id, courseDto));
    }

    @PostMapping("/{courseId}/groups/{groupId}")
    public ResponseEntity<CourseDto> addGroupInCourse(@PathVariable Long groupId, @PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.addGroupInCourse(groupId, courseId));
    }

    @DeleteMapping("/{courseId}/groups/{groupId}")
    public ResponseEntity<CourseDto> deleteGroupInCourse(@PathVariable Long groupId, @PathVariable Long courseId) {
        return ResponseEntity.ok(courseService.deleteGroupInCourse(groupId, courseId));
    }
}