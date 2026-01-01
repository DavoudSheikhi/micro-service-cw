package ir.intellij.school.service;

import ir.intellij.school.model.School;

import java.util.List;

public interface SchoolService {
    School findById(long id);

    List<School> findAll();

    School save(School school);

    void delete(School school);
}
