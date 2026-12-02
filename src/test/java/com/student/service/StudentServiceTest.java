package com.student.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.student.core.Student;

public class StudentServiceTest {

    @Test
    public void testStudentServiceBean() {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");

        StudentService studentService = context.getBean("studentService", StudentService.class);

        assertNotNull(studentService);

        Student student = new Student(1L, "Luis", "luis@email.com");
        studentService.registerStudent(student);

        assertEquals(1, studentService.getAllStudents().size());

        ((ClassPathXmlApplicationContext) context).close();
    }
}