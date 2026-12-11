package com.student.service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import com.student.core.Student;
import com.student.dao.StudentDao;
import jakarta.inject.Inject; 
 
public class StudentServiceImpl implements StudentService {

    @Value("${max}")
    private int numberOfStudents;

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

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Collection<Student> getDepartments() {
        // Se por algum motivo o department vier null, usa o valor do properties
        String deptFilter = department != null ? department : "English Literature";
        return studentDao.findAll().stream()
                .filter(s -> deptFilter.equals(s.getDept()))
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
@Override
public Collection<Student> getAllStudentsInDepartment(String department, String lastNameLike) {
    return studentDao.findAll()
            .stream()
            .filter(p -> p.getDept().equals(department))
            .filter(p -> p.getSurname() != null && p.getSurname().contains(lastNameLike))
            .collect(Collectors.toList());
}
@Override
public void add(Student student) {
    if (student.getFirstName() != null && student.getSurname() != null && student.getDept() != null) {
        studentDao.add(student);
    }
}
} 