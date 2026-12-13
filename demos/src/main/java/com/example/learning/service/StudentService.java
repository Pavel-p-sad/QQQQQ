package com.example.learning.service;
import com.example.learning.dto.StudentDto;
import com.example.learning.entity.Group;
import com.example.learning.entity.Student;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.StudentMapper;
import com.example.learning.repository.GroupRepository;
import com.example.learning.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final GroupRepository groupRepository;

    @Transactional(readOnly = true)
    public StudentDto findById(long id) {
        return studentMapper.toDto(studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found")));
    }

    public Page<StudentDto> findAll(Pageable pageable) {
        return studentRepository.findAll(pageable).map(studentMapper::toDto);
    }

    @Transactional
    public StudentDto create(StudentDto studentDto) {
        if (studentDto.groupsIds() == null || studentDto.groupsIds().isEmpty()) {
            throw new IllegalArgumentException("Student must be in at least one group");
        }
        Set<Group> groups = new HashSet<>();
        for (Long groupId : studentDto.groupsIds()) {
            Group group = groupRepository.findById(groupId)
                    .orElseThrow(() -> new NotFoundException("Group not found: " + groupId));
            groups.add(group);
        }
        Student student = new Student(studentDto.firstName(), studentDto.lastName());
        student.setGroups(groups);
        for (Group group : groups) {
            group.getStudents().add(student);
        }
        Student saved = studentRepository.save(student);
        return studentMapper.toDto(saved);
    }

    @Transactional
    public void delete(long id) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        studentRepository.delete(s);
        }

    @Transactional
    public StudentDto update(Long id, StudentDto studentDto) {
        Student s = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        if  (studentDto.firstName() != null) {
            s.setFirstName(studentDto.firstName());
        }
        if (studentDto.lastName() != null) {
            s.setLastName(studentDto.lastName());
        }
        return studentMapper.toDto(s);
    }

    public StudentDto addStudentToGroup(long studentId, long groupId) {
        Group g = groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        Student st = studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        g.getStudents().add(st);
        st.getGroups().add(g);
        groupRepository.save(g);
        return studentMapper.toDto(st);
    }

    public StudentDto removeStudentFromGroup(long studentId, long groupId) {
        Group g = groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        Student st = studentRepository.findById(studentId)
                .orElseThrow(() -> new NotFoundException("Student not found"));
        if (st.getGroups().size() <= 1){
            throw new IllegalArgumentException("Student must be in at least one group");
        }
        st.getGroups().remove(g);
        g.getStudents().remove(st);
        studentRepository.save(st);
        return studentMapper.toDto(st);
    }
}