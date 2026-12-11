package com.student.dao;

import java.util.ArrayList;
import java.util.List;
import com.student.core.Student;

public class StudentDaoImpl implements StudentDao {

    private List<Student> students = new ArrayList<>();

    public StudentDaoImpl() {
        Student s1 = new Student(1L, "Peter Parker", "peter@college.com");
        s1.setDept("English Literature");
        students.add(s1);

        Student s2 = new Student(2L, "Maria Santos", "maria@college.com");
        s2.setDept("English Literature");
        students.add(s2);

        Student s3 = new Student(11L, "Tom Hanks", "tom@college.com");
        s3.setDept("English Literature");
        students.add(s3);

        Student s4 = new Student(12L, "Ana Costa", "ana@college.com");
        s4.setDept("Computer Science");
        students.add(s4);
    }

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public Student findById(Long id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }
    @Override
public void add(Student student) {
    long id = students.stream()
            .mapToLong(s -> s.getId())
            .max()
            .orElse(0L) + 1;
    student.setId(id);
    students.add(student);
}
}