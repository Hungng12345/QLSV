package com.example.maven.service;

import com.example.maven.model.Student;
import com.example.maven.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    
    @Autowired 
    private StudentRepository studentRepository;

    public List<Student> findAllStudents() { 
        return studentRepository.findAll(); 
    }

    public Student saveStudent(Student student) { 
        return studentRepository.save(student); 
    }
}