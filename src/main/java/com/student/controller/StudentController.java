package com.student.controller;

import java.net.URI;
import java.util.Collection;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.student.StudentProperties;
import com.student.core.Student;
import com.student.service.StudentService;
import jakarta.inject.Inject;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Inject
    private StudentProperties studentProperties;

    @Inject
    private StudentService studentService;

    // Lab 5.1 - já tinhas certo
    @GetMapping("/msg")
    public String getMessage(@RequestHeader("user-agent") String userAgent) {
        return studentProperties.getGreeting() + " " + userAgent;
    }

    // Lab 5.1 - corrigido: get() -> getStudentById()
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable("id") long id) {
        return studentService.getStudentById(id);
    }

    // Lab 5.1 - corrigido: get() -> getStudentById()
    @GetMapping("/single")
    public Student getSingleStudent(@RequestParam("id") Optional<Long> optional) {
        return studentService.getStudentById(optional.orElse(11L));
    }

    // Lab 5.2 - novo
    @GetMapping("/search/{department}")
    public Collection<Student> getStudentsPerDepartment(
            @PathVariable("department") String department,
            @RequestParam("name") Optional<String> optional) {
        return studentService.getAllStudentsInDepartment(department, optional.orElse(""));
    }

    @GetMapping
    public Collection<Student> getAll() {
        return studentService.getAllStudents();
    }
    @PostMapping
public ResponseEntity<String> addStudent(@RequestBody Student student) {
    studentService.add(student);
    if (student.getId() != null && student.getId() > 0) {
        URI uri = URI.create("/college/student/" + student.getId());
        return ResponseEntity.accepted().location(uri).build();
    } else {
        return ResponseEntity.badRequest().build();
    }
}
}