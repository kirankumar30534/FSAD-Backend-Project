package com.SPA.service;

import com.SPA.entity.Faculty;
import com.SPA.entity.Marks;
import com.SPA.entity.Subject;
import java.util.List;

public interface FacultyService {
    public Faculty verifyFacultyLogin(String email, String password);
    public String addSubject(Subject subject);
    public List<Subject> getSubjectsByFaculty(int facultyId);
    public String deleteSubject(int id);

    public String addMarks(Marks marks);
    public String updateMarks(int id, int marksObtained);
    public List<Marks> getMarksBySubject(int subjectId);
}