package com.SPA.service;

import com.SPA.entity.Marks;
import com.SPA.entity.Student;
import com.SPA.entity.Subject;
import java.util.List;

public interface StudentService {
	
	// login
    Student verifyStudentLogin(String email, String password);
    
    Student getStudentById(int id);

    // Subject operations
    List<Subject> getAllSubjects();

    // Marks operations
    List<Marks> getMarksByStudent(int studentId);
    
    // Student acc creation
    String studentRegistration(Student student);
}