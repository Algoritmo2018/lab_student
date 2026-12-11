package com.student.service;

import java.util.Collection;
import java.util.List;
import com.student.core.Student;

public interface StudentService {
    void registerStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(Long id);
    Collection<Student> getDepartments();
    Collection<Student> getAllStudentsInDepartment(String department, String lastNameLike);
    void add(Student student);
}