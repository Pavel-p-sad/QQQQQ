package com.example.learning.service;
import com.example.learning.dto.TimetableDto;
import com.example.learning.entity.Course;
import com.example.learning.entity.Group;
import com.example.learning.entity.Teacher;
import com.example.learning.entity.Timetable;
import com.example.learning.exception.NotFoundException;
import com.example.learning.mappers.TimetableMapper;
import com.example.learning.repository.CourseRepository;
import com.example.learning.repository.GroupRepository;
import com.example.learning.repository.TeacherRepository;
import com.example.learning.repository.TimetableRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TimetableService {
    private final TimetableRepository timetableRepository;
    private final TimetableMapper timetableMapper;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public TimetableDto findById(Long id) {
        return timetableMapper.toDto(timetableRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Timetable not found")));
    }

    public Page<TimetableDto> findAll(Pageable pageable) {
        return timetableRepository.findAll(pageable).map(timetableMapper::toDto);
    }

    @Transactional
    public TimetableDto create(TimetableDto timetableDto) {
        Timetable tT = new Timetable();
        Group q = groupRepository.findById(timetableDto.groupId())
                .orElseThrow(() -> new NotFoundException("Group not found"));
        tT.setGroup(q);
        Teacher t = teacherRepository.findById(timetableDto.teacherId())
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        tT.setTeacher(t);
        Course c = courseRepository.findById(timetableDto.courseId())
                .orElseThrow(() -> new NotFoundException("Course not found"));
        tT.setCourse(c);
        if (timetableDto.startTime() != null) {
            LocalDateTime timeS = timetableDto.startTime();
            tT.setStartTime(timeS);
        }
        if(timetableDto.endTime() != null) {
            LocalDateTime timeE = timetableDto.endTime();
            tT.setEndTime(timeE);
        }
        Timetable saved = timetableRepository.save(tT);
        q.getTimetables().add(saved);
        t.getTimetables().add(saved);
        c.getTimetables().add(saved);
        return timetableMapper.toDto(saved);
    }

    @Transactional
    public void delete(Long id) {
        if(timetableRepository.existsById(id)) {
            timetableRepository.deleteById(id);
        } else {
            throw new NotFoundException("Timetable not found");
        }
    }

    @Transactional
    public TimetableDto update(Long id, TimetableDto timetableDto) {
        Timetable t = timetableRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Timetable not found"));
        if (timetableDto.groupId() != null){
            Group g = groupRepository.findById(timetableDto.groupId())
                    .orElseThrow(() -> new NotFoundException("Group not found"));
            t.setGroup(g);
        }
        if (timetableDto.teacherId() != null){
            Teacher te = teacherRepository.findById(timetableDto.teacherId())
                    .orElseThrow(() -> new NotFoundException("Teacher not found"));
            t.setTeacher(te);
        }
        if (timetableDto.courseId() != null){
            Course cu = courseRepository.findById(timetableDto.courseId())
                    .orElseThrow(() -> new NotFoundException("Course not found"));
            t.setCourse(cu);
        }
        if (timetableDto.startTime() != null) {
            t.setStartTime(timetableDto.startTime());
        }
        if (timetableDto.endTime() != null) {
            t.setEndTime(timetableDto.endTime());
        }
        return timetableMapper.toDto(timetableRepository.save(t));
    }

    @Transactional
    public TimetableDto deleteTime(Long id) {
        Timetable t = timetableRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Timetable not found"));
        t.setStartTime(null);
        t.setEndTime(null);
        Timetable saved = timetableRepository.save(t);
        return timetableMapper.toDto(saved);
    }

    @Transactional
    public Set<TimetableDto> getTimetableForGroup(Long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new NotFoundException("Group not found"));
        Set<TimetableDto> timetableDto = new HashSet<>();
        for(Timetable t : group.getTimetables()) {
            timetableDto.add(timetableMapper.toDto(t));
        }
        return timetableDto;
    }

    @Transactional
    public Set<TimetableDto> getTimetableForTeacher(Long teacherId) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new NotFoundException("Teacher not found"));
        Set<TimetableDto> timetableDto = new HashSet<>();
        for(Timetable t : teacher.getTimetables()) {
            timetableDto.add(timetableMapper.toDto(t));
        }
        return timetableDto;
    }
}