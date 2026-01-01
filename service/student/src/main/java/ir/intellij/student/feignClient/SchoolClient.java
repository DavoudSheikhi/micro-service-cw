package ir.intellij.student.feignClient;

import ir.intellij.student.model.School;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("school")
public interface SchoolClient {

    @GetMapping("/api/schools/{id}")
    School findById(@PathVariable("id") Long id);
}
