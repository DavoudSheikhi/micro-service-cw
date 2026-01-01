package ir.intellij.school.controller;

import ir.intellij.school.model.School;
import ir.intellij.school.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schools")
@RequiredArgsConstructor
public class SchoolController {

    private final SchoolService schoolService;

    @GetMapping
    public List<School> findAll() {
        List<School> all = schoolService.findAll();
        return all;
    }

    @PostMapping
    public School save(@RequestBody School school) {
        return schoolService.save(school);
    }

    @GetMapping("/{id}")
    public School findById(@PathVariable("id") Integer id) {
        return schoolService.findById(id);
    }

}
