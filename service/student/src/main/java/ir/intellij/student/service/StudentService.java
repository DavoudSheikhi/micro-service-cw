package ir.intellij.student.service;

import ir.intellij.student.model.Student;

import java.util.List;

public interface StudentService {
    Student findById(long id);

    List<Student> findAll();

    Student save(Student student);

    void delete(Student student);
}
