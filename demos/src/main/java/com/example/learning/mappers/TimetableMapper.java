package com.example.learning.mappers;
import com.example.learning.dto.TimetableDto;
import com.example.learning.entity.Course;
import com.example.learning.entity.Group;
import com.example.learning.entity.Teacher;
import com.example.learning.entity.Timetable;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TimetableMapper {
    @Mapping(source = "group", target = "groupId")
    @Mapping(source = "teacher", target = "teacherId")
    @Mapping(source = "course", target = "courseId")
    TimetableDto toDto(Timetable timetable);

    default Long map(Group group) {
        if (group == null) {
            return null;
        }
        return group.getId();
    }
    default Long map(Teacher teacher) {
        if (teacher == null) {
            return null;
        }
        return teacher.getId();
    }
    default Long map(Course course) {
        if (course == null) {
            return null;
        }
        return course.getId();
    }
}