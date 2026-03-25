package com.example.maven.model;

import jakarta.persistence.*;

@Entity
public class Instructor {
    
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;
    
    private String fullName; 
    private String email; 
    private String degree;
    
    public Instructor() {} 

    // Getters và Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDegree() { return degree; }
    public void setDegree(String degree) { this.degree = degree; }
}