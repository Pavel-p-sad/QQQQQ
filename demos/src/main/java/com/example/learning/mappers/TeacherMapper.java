package com.example.learning.mappers;
import com.example.learning.dto.TeacherDto;
import com.example.learning.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    TeacherDto toDto(Teacher teacher);
}
