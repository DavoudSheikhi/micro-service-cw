package ir.intellij.school.service;

import ir.intellij.school.model.School;
import ir.intellij.school.repository.SchoolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements SchoolService {

    private final SchoolRepository schoolRepository;

    @Override
    public School findById(long id) {
        return schoolRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("School not found"));
    }

    @Override
    public List<School> findAll() {
        return schoolRepository.findAll();

    }

    @Override
    public School save(School school) {
        return schoolRepository.save(school);
    }

    @Override
    public void delete(School school) {
        schoolRepository.delete(school);
    }
}
