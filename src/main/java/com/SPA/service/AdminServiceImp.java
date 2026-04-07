package com.SPA.service;

import com.SPA.entity.Admin;
import com.SPA.entity.Faculty;
import com.SPA.entity.Student;
import com.SPA.repository.AdminRepository;
import com.SPA.repository.FacultyRepository;
import com.SPA.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AdminServiceImp implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Admin verifyAdminLogin(String username, String password) {
        return adminRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public String addFaculty(Faculty faculty) {
        facultyRepository.save(faculty);
        return "Faculty added successfully";
    }

    @Override
    public List<Faculty> getAllFaculty() {
        return facultyRepository.findAll();
    }

    @Override
    public boolean deleteFacultyById(int id) {
    	
        if(facultyRepository.existsById(id)) 
        {
        	
        	facultyRepository.deleteById(id);
        	
             return true;
        }
        return false;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public boolean deleteStudentById(int id) {
    	
        if(studentRepository.existsById(id))
        	{
        	studentRepository.deleteById(id);
        	return true;
        	
        	}
        		
        return false;
    }
}