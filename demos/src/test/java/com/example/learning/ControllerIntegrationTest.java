package com.example.learning;
import com.example.learning.dto.ErrorDto;
import com.example.learning.dto.GroupDto;
import com.example.learning.dto.StudentDto;
import com.example.learning.dto.TeacherDto;
import com.example.learning.repository.CourseRepository;
import com.example.learning.repository.GroupRepository;
import com.example.learning.repository.StudentRepository;
import com.example.learning.repository.TeacherRepository;
import com.example.learning.service.GroupService;
import com.example.learning.service.TeacherService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@SpringBootTest(webEnvironment = RANDOM_PORT)
@Testcontainers
public class ControllerIntegrationTest {

    @Container
    static PostgreSQLContainer postgreSQLContainer =
            new PostgreSQLContainer<>("postgres:16");

    private GroupDto group;

    @Autowired
    private TeacherService teacherService;
    @Autowired
    private GroupService groupService;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private GroupRepository groupRepository;
    @Autowired
    private TeacherRepository teacherRepository;
    @Autowired
    private TestRestTemplate restTemplate;

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", ControllerIntegrationTest.postgreSQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", ControllerIntegrationTest.postgreSQLContainer::getUsername);
        registry.add("spring.datasource.password", ControllerIntegrationTest.postgreSQLContainer::getPassword);
    }

    @BeforeEach
    void init() {
        TeacherDto teacher = teacherService.create(new TeacherDto(null, "Teacher1", "One"));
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
    void shouldCreateStudentAndGroup(){
        Set<Long> groups = new HashSet<>();
        groups.add(group.id());
            StudentDto sD = new StudentDto(null, "Stud1", "Stud11", groups);
            ResponseEntity<StudentDto> newSt = restTemplate.postForEntity("/api/v1/students/", sD, StudentDto.class);
        assertNotNull(newSt.getBody());
        Long studentId = newSt.getBody().id();

        assertEquals(HttpStatus.CREATED, newSt.getStatusCode());
        assertEquals("Stud11", newSt.getBody().lastName());
        assertTrue(newSt.getBody().groupsIds().contains(group.id()));

        ResponseEntity<GroupDto> groupResp = restTemplate.getForEntity("/api/v1/groups/" + group.id(), GroupDto.class);
        assertTrue(Objects.requireNonNull(groupResp.getBody()).studentIds().contains(studentId));

        ResponseEntity<StudentDto> studentResponse = restTemplate.getForEntity("/api/v1/students/" + studentId, StudentDto.class);
        assertTrue(studentResponse.getBody().groupsIds().contains(group.id()));
    }

    @Test
    void shouldReturn404WhenStudentNotFound() {
        ResponseEntity<ErrorDto> response = restTemplate.getForEntity(
                "/api/v1/students/999999", ErrorDto.class);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().status());
    }


}