package com.student.service;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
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

        // Registar 3 para testar o limit
        studentService.registerStudent(new Student(1L, "Luis", "luis@email.com"));
        studentService.registerStudent(new Student(2L, "Ana", "ana@email.com"));
        studentService.registerStudent(new Student(3L, "Joao", "joao@email.com"));

        // Teste do lab: tem de devolver só 2 por causa do numberOfStudents = 2
        assertThat(studentService.getAllStudents().size(), equalTo(2));

        studentService.getAllStudents().forEach(p -> {
            System.out.printf("%-10s %-10s%n", p.getName(), p.getEmail());
        });

        ((ClassPathXmlApplicationContext) context).close();
    }
}