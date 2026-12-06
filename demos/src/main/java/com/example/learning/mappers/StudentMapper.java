package com.example.learning.mappers;
import com.example.learning.dto.StudentDto;
import com.example.learning.entity.Group;
import com.example.learning.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    @Mapping(source = "groups", target = "groupsIds")
    StudentDto toDto(Student student);

    default Long map(Group group) {
        if (group == null) {
            return null;
        } else {
            return group.getId();
        }
    }
}
