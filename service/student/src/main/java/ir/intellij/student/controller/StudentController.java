package ir.intellij.student.controller;

import ir.intellij.student.InformationDTO;
import ir.intellij.student.feignClient.SchoolClient;
import ir.intellij.student.model.School;
import ir.intellij.student.model.Student;
import ir.intellij.student.service.StudentService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final SchoolClient schoolClient;

    @GetMapping
    public List<Student> findAll() {
        List<Student> all = studentService.findAll();
        return all;
    }

    @PostMapping
    public InformationDTO save(@RequestBody Student student) {
        Student saved = studentService.save(student);
        School school = schoolClient.findById(saved.getSchoolId());
        InformationDTO informationDTO = new InformationDTO(saved.getName(),
                saved.getAge(),
                school.getId(),
                school.getName(),
                school.getAddress());
        return informationDTO;
    }

    @GetMapping("/{id}")
    public Student findById(@PathVariable("id") Integer id) {
        return studentService.findById(id);
    }
}
