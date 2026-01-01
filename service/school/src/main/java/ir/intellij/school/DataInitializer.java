package ir.intellij.school;

import ir.intellij.school.model.School;
import ir.intellij.school.service.SchoolService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final SchoolService schoolService;

    @Override
    public void run(String... args) throws Exception {
        School school1 = School.builder()
                .name("Amirkabir")
                .address("tehran")
                .build();

        School school2 = School.builder()
                .name("name2")
                .address("address2")
                .build();
        schoolService.save(school1);
        schoolService.save(school2);
    }
}
