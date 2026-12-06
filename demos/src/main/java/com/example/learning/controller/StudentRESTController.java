package com.example.learning.controller;
import com.example.learning.dto.StudentDto;
import com.example.learning.service.StudentService;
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

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentRESTController {
    private final StudentService studentService;

    @GetMapping("/all")
    public ResponseEntity<Page<StudentDto>> findAll(Pageable pageable) {
        return ResponseEntity.ok(studentService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.findById(id));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.ok("Student has been deleted");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<StudentDto> update(@PathVariable Long id, @Valid @RequestBody StudentDto studentDto) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.update(id, studentDto));
    }

    @PostMapping("/create")
    public ResponseEntity<StudentDto> create(@Valid @RequestBody StudentDto studentDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(studentDto));
    }

    @PutMapping("/{studentId}/groups/{groupId}")
    public ResponseEntity<StudentDto> addStudentToGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.addStudentToGroup(studentId, groupId));
    }

    @DeleteMapping("/{studentId}/groups/{groupsId}")
    public ResponseEntity<StudentDto> removeStudentFromGroup(@PathVariable Long studentId, @PathVariable Long groupsId) {
        return ResponseEntity.status(HttpStatus.OK).body(studentService.removeStudentFromGroup(studentId, groupsId));
    }
}