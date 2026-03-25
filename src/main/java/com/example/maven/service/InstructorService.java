package com.example.maven.service;

import com.example.maven.model.Instructor;
import com.example.maven.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InstructorService {
    
    @Autowired 
    private InstructorRepository instructorRepository;

    public List<Instructor> findAllInstructors() { 
        return instructorRepository.findAll(); 
    }

    public Instructor saveInstructor(Instructor instructor) { 
        return instructorRepository.save(instructor); 
    }
}