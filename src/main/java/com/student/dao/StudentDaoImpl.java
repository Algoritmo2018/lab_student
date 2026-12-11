package com.student.dao;

import java.util.ArrayList;
import java.util.List;
import com.student.core.College;
import com.student.core.Student;

public class StudentDaoImpl implements StudentDao {

    private List<Student> students = new ArrayList<>();

    public StudentDaoImpl() {
        College texas = new College("【entity-Texas State University¦canonical_name=Texas State University】", "601 University Dr", "San Marcos", "Texas");
        College boston = new College("【entity-Boston College¦canonical_name=Boston College】", "140 Commonwealth Avenue", "Chestnut Hill", "Massachusetts");

        Student s1 = new Student(1L, "Eric", "Colbert", "English Literature", 145.00);
        s1.setCollege(texas);
        students.add(s1);

        Student s2 = new Student(2L, "Mary", "Contrary", "Physics", 155.00);
        s2.setCollege(texas);
        students.add(s2);

        Student s3 = new Student(3L, "Jason", "Stewart", "English Literature", 145.00);
        s3.setCollege(texas);
        students.add(s3);

        Student s4 = new Student(4L, "Ester", "Smith", "Physics", 155.00);
        s4.setCollege(boston);
        students.add(s4);

        Student s5 = new Student(5L, "Ann", "Taylor", "English Literature", 145.00);
        s5.setCollege(boston);
        students.add(s5);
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
        // Se o cliente não mandou college, mete um por defeito
        if (student.getCollege() == null) {
            student.setCollege(new College("Boston College", "140 Commonwealth Avenue", "Chestnut Hill", "Massachusetts"));
        }
        students.add(student);
    }
}