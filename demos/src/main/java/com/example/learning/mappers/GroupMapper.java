package com.example.learning.mappers;
import com.example.learning.dto.GroupDto;
import com.example.learning.entity.Course;
import com.example.learning.entity.Group;
import com.example.learning.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    @Mapping(source = "students", target = "studentIds")
    @Mapping(source = "courses", target = "courseId")
    GroupDto toDto(Group group);

    default Long map(Student student){
        if (student == null){
            return null;
        }
        return student.getId();
    }
    default Long map(Course course){
        if (course == null){
            return null;
        }
        return course.getId();
    }
}