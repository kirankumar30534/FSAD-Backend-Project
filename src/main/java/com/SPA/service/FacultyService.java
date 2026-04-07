package com.SPA.service;

import com.SPA.entity.Faculty;
import com.SPA.entity.Marks;
import com.SPA.entity.Subject;
import java.util.List;

public interface FacultyService {
	
	// login operations 
    Faculty verifyFacultyLogin(String email, String password);

    
    // subject operations
    String addSubject(Subject subject);
    
    List<Subject> getSubjectsByFaculty(int facultyId);
    
    String deleteSubject(int id);
    
    // marks operations
    String addMarks(Marks marks);
    
    
    String updateMarks(int id, int marksObtained);
    
    
    List<Marks> getMarksBySubject(int subjectId);
}