package com.example.faculty.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.faculty.model.Faculty;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Object>{
    
}
