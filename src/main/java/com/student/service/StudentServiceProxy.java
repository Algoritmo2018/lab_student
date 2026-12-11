package com.student.service;

import java.util.Collection;
import java.util.List;
import java.util.logging.Logger;
import com.student.core.Student;

public class StudentServiceProxy implements StudentService {

    private static final Logger logger = Logger.getLogger(StudentServiceProxy.class.getName());
    private final StudentService realService;

    public StudentServiceProxy(StudentService realService) {
        this.realService = realService;
    }

    @Override
    public void registerStudent(Student student) {
        realService.registerStudent(student);
    }

    @Override
    public List<Student> getAllStudents() {
        logger.info("Chamando o serviço getAllStudents()");
        return realService.getAllStudents();
    }

    @Override
    public Student getStudentById(Long id) {
        logger.info("Chamando o serviço getStudentById()");
        return realService.getStudentById(id);
    }

    @Override
    public Collection<Student> getDepartments() {
        logger.info("Chamando o serviço getDepartments()");
        return realService.getDepartments();
    }
    @Override
public Collection<Student> getAllStudentsInDepartment(String department, String lastNameLike) {
    logger.info("Chamando o serviço getAllStudentsInDepartment()");
    return realService.getAllStudentsInDepartment(department, lastNameLike);
}
@Override
public void add(Student student) {
    logger.info("Chamando o serviço add()");
    realService.add(student);
}
}