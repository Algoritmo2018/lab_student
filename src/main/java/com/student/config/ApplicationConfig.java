package com.student.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import com.student.dao.StudentDao;
import com.student.dao.StudentDaoImpl;
import com.student.service.StudentService;
import com.student.service.StudentServiceImpl;
import com.student.service.StudentServiceProxy;

@Configuration
@PropertySource("classpath:application.properties")
public class ApplicationConfig {

    @Value("${max}")
    private int numberOfStudents;

    @Value("${department}")
    private String department;

    @Bean
    public StudentDao studentDao() {
        return new StudentDaoImpl();
    }

    @Bean
    @ConditionalOnExpression("'${env}' == 'prod'")
    public StudentService studentService() {
        StudentServiceImpl service = new StudentServiceImpl();
        service.setStudentDao(studentDao());
        service.setNumberOfStudents(numberOfStudents);
        service.setDepartment(department);
        return service;
    }

    @Bean
    @ConditionalOnExpression("'${env}' == 'test'")
    public StudentService studentServiceProxy() {
        StudentServiceImpl realService = new StudentServiceImpl();
        realService.setStudentDao(studentDao());
        realService.setNumberOfStudents(numberOfStudents);
        realService.setDepartment(department);
        return new StudentServiceProxy(realService);
    }
}