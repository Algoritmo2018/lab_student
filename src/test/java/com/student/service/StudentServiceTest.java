package com.student.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Collection;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import com.student.config.ApplicationConfig;
import com.student.core.Student;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = ApplicationConfig.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Test
    public void testStudentServiceBean() {
        assertNotNull(studentService);

        studentService.registerStudent(new Student(1L, "Luis", "luis@email.com"));
        studentService.registerStudent(new Student(2L, "Ana", "ana@email.com"));
        studentService.registerStudent(new Student(3L, "Joao", "joao@email.com"));

        assertThat(studentService.getAllStudents().size(), equalTo(2));

        studentService.getAllStudents().forEach(p -> {
            System.out.printf("%-10s %-10s%n", p.getName(), p.getEmail());
        });
    }

    @Test
    public void testFindStudentById() {
        studentService.registerStudent(new Student(1L, "Luis", "luis@email.com"));
        studentService.registerStudent(new Student(2L, "Ana", "ana@email.com"));
        studentService.registerStudent(new Student(3L, "Joao", "joao@email.com"));

        Student found = studentService.getAllStudents().stream()
                .filter(s -> s.getId().equals(1L))
                .findFirst()
                .orElse(null);

        assertNotNull(found);
        assertEquals("Luis", found.getName());
        assertEquals("luis@email.com", found.getEmail());
    }

    @Test
    public void testGetDepartments() {
        Student s1 = new Student(1L, "Luis", "luis@email.com");
        s1.setDept("English Literature");
        studentService.registerStudent(s1);

        Student s2 = new Student(2L, "Ana", "ana@email.com");
        s2.setDept("Mathematics");
        studentService.registerStudent(s2);

        Student s3 = new Student(3L, "Joao", "joao@email.com");
        s3.setDept("English Literature");
        studentService.registerStudent(s3);

        Collection<Student> departments = studentService.getDepartments();

        assertNotNull(departments);
        assertEquals(2, departments.size());

        departments.forEach(p -> {
            System.out.printf("%-10s %-10s %-20s%n", p.getName(), p.getEmail(), p.getDept());
            assertEquals("English Literature", p.getDept());
        });
    }
}