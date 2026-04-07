package com.SPA.service;

import com.SPA.entity.Admin;
import com.SPA.entity.Faculty;
import com.SPA.entity.Student;
import java.util.List;

public interface AdminService {
	
	
    Admin verifyAdminLogin(String username, String password);
    
    // Faculty operations
    
    public String addFaculty(Faculty faculty);
    
    public List<Faculty> getAllFaculty();
    
    public boolean deleteFacultyById(int id);
    
    // Student operations
    public List<Student> getAllStudents();
    
    public boolean deleteStudentById(int id);
}