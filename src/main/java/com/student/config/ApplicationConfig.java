package com.student.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import com.student.dao.StudentDao;
import com.student.dao.StudentDaoImpl;
import com.student.service.StudentService;
import com.student.service.StudentServiceImpl;

@Configuration
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Value("${max}")
    private int numberOfStudents;

    @Bean
    public StudentDao studentDao() {
        return new StudentDaoImpl();
    }

    @Bean
    public StudentService studentService() {
        StudentServiceImpl service = new StudentServiceImpl();
        service.setStudentDao(studentDao());
        service.setNumberOfStudents(numberOfStudents);
        return service;
    }
}