package com.example.maven.controller;

import com.example.maven.model.*;
import com.example.maven.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/management") 
public class ManagementController {

    @Autowired private StudentService studentService;
    @Autowired private DepartmentService departmentService;
    @Autowired private InstructorService instructorService;
    @Autowired private CourseService courseService;

    // --- A. API QUẢN LÝ SINH VIÊN (/students) ---
    @GetMapping("/students") 
    public List<Student> getAllStudents() { 
        return studentService.findAllStudents(); 
    }

    @PostMapping("/students")
    public Student createStudent(@RequestBody Student student) { 
        return studentService.saveStudent(student); 
    }

    // --- B. API QUẢN LÝ KHOA (/departments) ---
    @GetMapping("/departments")
    public List<Department> getAllDepartments() { 
        return departmentService.findAllDepartments(); 
    }

    @PostMapping("/departments")
    public Department createDepartment(@RequestBody Department department) { 
        return departmentService.saveDepartment(department); 
    }
    
    // --- C. API QUẢN LÝ GIẢNG VIÊN (/instructors) ---
    @GetMapping("/instructors")
    public List<Instructor> getAllInstructors() { 
        return instructorService.findAllInstructors(); 
    }

    @PostMapping("/instructors")
    public Instructor createInstructor(@RequestBody Instructor instructor) { 
        return instructorService.saveInstructor(instructor); 
    }

    // --- D. API QUẢN LÝ HỌC PHẦN (/courses) --
    @GetMapping("/courses")
    public List<Course> getAllCourses() { 
        return courseService.findAllCourses(); 
    }

    @PostMapping("/courses")
    public Course createCourse(@RequestBody Course course) { 
        return courseService.saveCourse(course); 
    }
}