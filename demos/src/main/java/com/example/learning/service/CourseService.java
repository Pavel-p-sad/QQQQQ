package com.example.learning.service;
import com.example.learning.dto.CourseDto;
import com.example.learning.entity.Course;
import com.example.learning.entity.Group;
import com.example.learning.entity.Teacher;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.CourseMapper;
import com.example.learning.repository.CourseRepository;
import com.example.learning.repository.GroupRepository;
import com.example.learning.repository.TeacherRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final TeacherRepository teacherRepository;
    GroupRepository groupRepository;

    public CourseDto findById(Long id) {
        return courseMapper.toDto(courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found")));
    }

    public Page<CourseDto> findAll(Pageable pageable) {
        return courseRepository.findAll(pageable).map(courseMapper::toDto);
    }

    @Transactional
    public CourseDto create(CourseDto courseDto) {
        Teacher t = teacherRepository.findById(courseDto.teacherId())
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        Course course = new Course(courseDto.name(),
                courseDto.descriptions(), t);
        Course s = courseRepository.save(course);
        return courseMapper.toDto(s);
    }

    @Transactional
    public void delete(Long id) {
        if(courseRepository.existsById(id)) {
            courseRepository.deleteById(id);
        } else {
            throw new NotFoundException("Course not found");
        }
    }

    @Transactional
    public CourseDto update(Long id, CourseDto courseDto) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found"));
        if(courseDto.descriptions() != null) {
            c.setDescription(courseDto.descriptions());
        }
        if (courseDto.teacherId() != null) {
            Teacher t = teacherRepository.findById(courseDto.teacherId())
                    .orElseThrow(() -> new NotFoundException("Teacher not found"));
            c.setTeacher(t);
        }
        if (courseDto.name() != null) {
            c.setName(courseDto.name());
        }
        return courseMapper.toDto(courseRepository.save(c));
    }

    @Transactional
    public CourseDto addGroupInCourse(Long groupId, Long courseId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found"));
        course.getGroups().add(group);
        group.getCourses().add(course);
        Course c = courseRepository.save(course);
        return courseMapper.toDto(c);
    }

    @Transactional
    public CourseDto deleteGroupInCourse(Long groupId, Long courseId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found"));
        course.getGroups().remove(group);
        group.getCourses().remove(course);
        Course c = courseRepository.save(course);
        return courseMapper.toDto(c);
    }

}