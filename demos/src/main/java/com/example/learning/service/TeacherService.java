package com.example.learning.service;
import com.example.learning.dto.TeacherDto;
import com.example.learning.entity.Teacher;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.TeacherMapper;
import com.example.learning.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TeacherService {
    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherDto findById(Long id) {
        return teacherMapper.toDto(teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found")));
    }

    public Page<TeacherDto> findAll(Pageable pageable) {
        return teacherRepository.findAll(pageable).map(teacherMapper::toDto);
    }

    @Transactional
    public TeacherDto create(TeacherDto teacherDto) {
        Teacher t = new Teacher(teacherDto.firstName(), teacherDto.lastName());
        Teacher saved = teacherRepository.save(t);
        return teacherMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        if (teacherRepository.existsById(id)) {
            teacherRepository.deleteById(id);
        } else {
            throw new NotFoundException("Teacher not found");
        }
    }

    @Transactional
    public TeacherDto update(Long id, TeacherDto teacherDto) {
        Teacher t =  teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        if  (teacherDto.firstName() != null) {
            t.setFirstName(teacherDto.firstName());
        }
        if (teacherDto.lastName() != null) {
            t.setLastName(teacherDto.lastName());
        }
        return teacherMapper.toDto(teacherRepository.save(t));
    }


}