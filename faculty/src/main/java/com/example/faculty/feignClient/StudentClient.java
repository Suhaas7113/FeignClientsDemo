package com.example.faculty.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.faculty.model.StudentDTO;

@FeignClient(name = "student",url = "http://localhost:8080")
public interface StudentClient {
    @GetMapping("/student/{id}")
    StudentDTO getStudentById(@PathVariable("id") int id);

}
