package com.student.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.student.config.ApplicationConfig;
import com.student.core.Student;

public class StudentServiceTest {

    private AnnotationConfigApplicationContext context;
    private StudentService studentService;

    @BeforeEach
    void setUp() {
        context = new AnnotationConfigApplicationContext(ApplicationConfig.class);
        studentService = context.getBean(StudentService.class);
    }

    @AfterEach
    void tearDown() {
        context.close();
    }

    @Test
    public void testStudentServiceBean() {
        assertNotNull(studentService);

        // Registar 3 para testar o limit
        studentService.registerStudent(new Student(1L, "Luis", "luis@email.com"));
        studentService.registerStudent(new Student(2L, "Ana", "ana@email.com"));
        studentService.registerStudent(new Student(3L, "Joao", "joao@email.com"));

        // Teste do lab: tem de devolver só 2 por causa do numberOfStudents = 2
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
}