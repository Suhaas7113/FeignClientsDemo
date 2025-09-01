package com.example.student.controller;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.student.model.FacultyDTO;

@FeignClient(name = "faculty",url ="http://localhost:8081")
public interface  FacultyClient {
    @GetMapping("/faculty/{id}")
    public FacultyDTO getFacultyById(@PathVariable("id") int id);
}
