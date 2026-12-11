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

        studentService.registerStudent(new Student(1L, "Luis", "Santos", "English Literature", 100.00));
        studentService.registerStudent(new Student(2L, "Ana", "Costa", "Mathematics", 100.00));
        studentService.registerStudent(new Student(3L, "Joao", "Silva", "English Literature", 100.00));

        assertThat(studentService.getAllStudents().size(), equalTo(2));

        studentService.getAllStudents().forEach(p -> {
            System.out.printf("%-10s %-10s%n", p.getFirstName(), p.getSurname());
        });
    }

     @Test
public void testFindStudentById() {
    // Usa um id que não existe nos semeados, senão o 1L já é o Eric
    studentService.registerStudent(new Student(99L, "Luis", "Santos", "English Literature", 100.00));
    studentService.registerStudent(new Student(100L, "Ana", "Costa", "Mathematics", 100.00));

    Student found = studentService.getStudentById(99L);

    assertNotNull(found);
    assertEquals("Luis", found.getFirstName());
    assertEquals("Santos", found.getSurname());
}

@Test
public void testGetDepartments() {
    Student s1 = new Student(1L, "Luis", "Santos", "English Literature", 100.00);
    studentService.registerStudent(s1);

    Student s2 = new Student(2L, "Ana", "Costa", "Mathematics", 100.00);
    studentService.registerStudent(s2);

    Student s3 = new Student(3L, "Joao", "Silva", "English Literature", 100.00);
    studentService.registerStudent(s3);

    Collection<Student> departments = studentService.getDepartments();

    assertNotNull(departments);
    // 3 semeados de English + 2 novos = 5
    assertEquals(5, departments.size());

    departments.forEach(p -> {
        System.out.printf("%-10s %-10s %-20s%n", p.getFirstName(), p.getSurname(), p.getDept());
        assertEquals("English Literature", p.getDept());
    });
}
}