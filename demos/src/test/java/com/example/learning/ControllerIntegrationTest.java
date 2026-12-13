package com.example.learning;
import com.example.learning.dto.ErrorDto;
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
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

public class ControllerIntegrationTest extends IntegrationTest{

    private GroupDto group;
    private TeacherDto teacher;

    @Autowired
    private CourseService courseService;
    @Autowired
    private StudentService studentService;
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

    @BeforeEach
    void init() {
        teacher = teacherService.create(
                new TeacherDto(null, "Teacher1", "One"));
        group = groupService.create(
                new GroupDto(null, "A", null, null));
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
        ResponseEntity<String> response = restTemplate.getForEntity(
                "/api/v1/students/999999", String.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertTrue(response.getBody().contains("Student not found"));
    }

    @Test
    void shouldCreateStudentAndGroupAndAddInCourse() {

        Set<Long> groupsId = Set.of(group.id());
        StudentDto student = studentService.create(
                new StudentDto(null, "Persona", "Two", groupsId));
        CourseDto course = courseService.create(
                new CourseDto(null, "Matan", "Matanalise", teacher.id(), null));
        courseService.addGroupInCourse(group.id(), course.id());

        assertTrue(studentService.findById(student.id())
                .groupsIds().contains(group.id()));
        assertTrue(courseService.findById(course.id())
                .groupId().contains(group.id()));
    }

    @Test
    void shouldUpdateStudent() {
        Set<Long> groupsId = Set.of(group.id());
        StudentDto student = studentService.create(
                new StudentDto(null, "Persona", "Two", groupsId));
        StudentDto upstudentDto = new  StudentDto(null, "Acson", "Went", groupsId);
        restTemplate.put("/api/v1/students/" + student.id(), upstudentDto);
        ResponseEntity<StudentDto> response2 = restTemplate
                .getForEntity("/api/v1/students/" + student.id(), StudentDto.class);
        assertEquals(HttpStatus.OK, response2.getStatusCode());
        assertEquals("Acson", response2.getBody().firstName());
        assertEquals("Went", response2.getBody().lastName());
        assertEquals(groupsId, response2.getBody().groupsIds());

    }

    @Test
    void shouldChangeGroupForStudent() {
        GroupDto groupB = groupService.create(new GroupDto(null, "B", null, null));
        Set<Long> groupsIdA = Set.of(group.id());
        StudentDto student = studentService.create(
                new StudentDto(null, "Ivan", "Fomin", groupsIdA));
        restTemplate.put("/api/v1/students/" + student.id() + "/groups/" + groupB.id(), null);
        restTemplate.delete("/api/v1/students/" + student.id() + "/groups/" + group.id());

        ResponseEntity<StudentDto> studentResp = restTemplate.getForEntity(
                "/api/v1/students/" + student.id(), StudentDto.class);
        assertTrue(studentResp.getBody().groupsIds().contains(groupB.id()));
        assertFalse(studentResp.getBody().groupsIds().contains(group.id()));
        ResponseEntity<GroupDto> groupAResp = restTemplate.getForEntity(
                "/api/v1/groups/" + group.id(), GroupDto.class);
        assertFalse(groupAResp.getBody().studentIds().contains(student.id()));
        ResponseEntity<GroupDto> groupBResp = restTemplate.getForEntity(
                "/api/v1/groups/" + groupB.id(), GroupDto.class);
        assertTrue(groupBResp.getBody().studentIds().contains(student.id()));
    }
}