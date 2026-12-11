package com.example.learning;
import com.example.learning.dto.CourseDto;
import com.example.learning.dto.GroupDto;
import com.example.learning.dto.StudentDto;
import com.example.learning.dto.TeacherDto;
import com.example.learning.repository.CourseRepository;
import com.example.learning.repository.GroupRepository;
import com.example.learning.repository.StudentRepository;
import com.example.learning.repository.TeacherRepository;
import com.example.learning.service.CourseService;
import com.example.learning.service.GroupService;
import com.example.learning.service.StudentService;
import com.example.learning.service.TeacherService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(webEnvironment = RANDOM_PORT)
@Testcontainers
public class ServiceIntegrationTest {

    @Container
    static PostgreSQLContainer postgreSQLContainer =
            new PostgreSQLContainer<>("postgres:16");

    private TeacherDto teacher;
    private GroupDto group;

    @Autowired
    private CourseService courseService;
    @Autowired
    private TeacherService teacherService;
    @Autowired
    private GroupService groupService;
    @Autowired
    private StudentService studentService;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private TeacherRepository teacherRepository;

    @DynamicPropertySource
    static void configurePropetries(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", ServiceIntegrationTest.postgreSQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", ServiceIntegrationTest.postgreSQLContainer::getUsername);
        registry.add("spring.datasource.password", ServiceIntegrationTest.postgreSQLContainer::getPassword);
    }
    @BeforeEach
    void init() {
        teacher = teacherService.create(new TeacherDto(null, "Teacher1", "One"));
        group = groupService.create(new GroupDto(null, "A", null, null));
    }

    @AfterEach
    void tearDown() {
        studentRepository.deleteAll();
        courseRepository.deleteAll();
        groupRepository.deleteAll();
        teacherRepository.deleteAll();
    }

    @Test
    void shouldCreateStudentAndGroupAndAddInCourse() {

        Set<Long> groupsId = Set.of(group.id());
        StudentDto student = studentService.create(
                new StudentDto(null, "Persona", "Two", groupsId));
        CourseDto course = courseService.create(
                new CourseDto(null, "Matan", "Matanalise", teacher.id(), null));
        courseService.addGroupInCourse(course.id(), group.id());

        assertTrue(studentService.findById(student.id())
                .groupsIds().contains(group.id()));
        assertTrue(courseService.findById(course.id())
                .groupId().contains(group.id()));
    }

    @Test
    void shouldAddAndRemoveStudentFromGroup() {

    }

}

