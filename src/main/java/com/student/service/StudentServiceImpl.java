package com.student.service;

import java.util.List;
import java.util.stream.Collectors;

import com.student.core.Student;
import com.student.dao.StudentDao;
import com.student.dao.StudentDaoImpl;

public class StudentServiceImpl implements StudentService { 
private int numberOfStudents;
    private StudentDao studentDao = new StudentDaoImpl();
    public StudentDao getStudentDao() {
        return studentDao;
    }

    public int getNumberOfStudents() {
    return numberOfStudents;
}

public void setNumberOfStudents(int numberOfStudents) {
    this.numberOfStudents = numberOfStudents;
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