package com.example.faculty.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.faculty.feignClient.StudentClient;
import com.example.faculty.model.Faculty;
import com.example.faculty.model.StudentDTO;
import com.example.faculty.service.FacultyService;

@RestController
@RequestMapping("/faculty")
public class FacultyController {

    @Autowired
    private StudentClient studentClient;
    
    private final FacultyService facultyService;

    public FacultyController(FacultyService facultyService){
        this.facultyService = facultyService;
    }

    @GetMapping("/{id}")
    public Faculty getFacultyById(@PathVariable int id){
        return facultyService.getFacultyById(id);
    }

    @GetMapping("/student/{id}")
    public StudentDTO getStudentById(@PathVariable("id") int id){
        return studentClient.getStudentById(id);
    }
}
