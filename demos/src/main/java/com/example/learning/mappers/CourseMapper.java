package com.example.learning.mappers;
import com.example.learning.dto.CourseDto;
import com.example.learning.entity.Course;
import com.example.learning.entity.Group;
import com.example.learning.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "groups", target = "groupId")
    @Mapping(source = "description", target = "descriptions")
    CourseDto toDto(Course course);

    default Long map(Teacher teacher) {
        return teacher != null ? teacher.getId() : null;
    }

    default Long map(Group group) {
        return group != null ? group.getId() : null;
    }
}