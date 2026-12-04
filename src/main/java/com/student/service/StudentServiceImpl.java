package com.student.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import com.student.core.Student;
import com.student.dao.StudentDao;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("studentService")
public class StudentServiceImpl implements StudentService {

    @Value("${max}")
    private int numberOfStudents;

    @Value("${department}")
    private String department;

    @Inject
    private StudentDao studentDao;

    @Value("#{studentDao.findAll().?[dept.equals('${department}')]}")
    private Collection<Student> departments = new ArrayList<Student>();

    public StudentDao getStudentDao() {
        return studentDao;
    }

    public int getNumberOfStudents() {
        return numberOfStudents;
    }

    public void setNumberOfStudents(int numberOfStudents) {
        this.numberOfStudents = numberOfStudents;
    }

    public Collection<Student> getDepartments() {
        // Filtra na hora, com os alunos que já foram registados
        // É o mesmo filtro do SPEL: dept == ${department}
        return studentDao.findAll().stream()
                .filter(s -> department != null && department.equals(s.getDept()))
                .collect(Collectors.toList());
    }

    public StudentServiceImpl() {
    }

    public void setStudentDao(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    @Override
    public void registerStudent(Student student) {
        studentDao.save(student);
    }

    @Override
    public List<Student> getAllStudents() {
        return studentDao.findAll().stream()
        .limit(numberOfStudents)
        .collect(Collectors.toList());
    }

    @Override
    public Student getStudentById(Long id) {
        return studentDao.findById(id);
    }
}