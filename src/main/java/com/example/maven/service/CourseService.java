package com.example.maven.service;

import com.example.maven.model.Course;
import com.example.maven.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
    
    @Autowired 
    private CourseRepository courseRepository;

    public List<Course> findAllCourses() { 
        return courseRepository.findAll(); 
    }

    public Course saveCourse(Course course) { 
        return courseRepository.save(course); 
    }
}