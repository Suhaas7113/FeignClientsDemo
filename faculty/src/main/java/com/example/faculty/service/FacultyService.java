package com.example.faculty.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.faculty.exception.RequestNotFoundException;
import com.example.faculty.model.Faculty;
import com.example.faculty.repository.FacultyRepository;
@Service
public class FacultyService {
    @Autowired
    private FacultyRepository facultyRepository;

    public Faculty getFacultyById(int id){
        return facultyRepository.findById(id).orElseThrow(() ->new RequestNotFoundException("Id not found"));
    }

    public Faculty createFaculty(Faculty faculty){
        return facultyRepository.save(faculty);
    }
}
