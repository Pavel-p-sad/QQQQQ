package com.example.learning.controller;
import com.example.learning.dto.GroupDto;
import com.example.learning.service.GroupService;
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
@RequestMapping("/api/v1/groups")
@RequiredArgsConstructor
public class GroupRESTController {
    private final GroupService groupService;

    @GetMapping("/all")
    public ResponseEntity<Page<GroupDto>> findAll(Pageable pageable) {
        return ResponseEntity.ok(groupService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<GroupDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(groupService.findById(id));
    }

    @PostMapping("/create")
    public ResponseEntity<GroupDto> create(@RequestBody GroupDto groupDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(groupService.create(groupDto));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        groupService.delete(id);
        return ResponseEntity.ok("Group has been deleted");
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<GroupDto> update(@PathVariable Long id, @Valid @RequestBody GroupDto groupDto) {
        return ResponseEntity.status(HttpStatus.OK).body(groupService.update(id, groupDto));
    }
}