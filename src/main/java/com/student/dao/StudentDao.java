package com.student.dao;

import java.util.List;
import com.student.core.Student;

public interface StudentDao {
    void save(Student student);
    List<Student> findAll();
    Student findById(Long id);
    void add(Student student);
}