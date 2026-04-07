package com.SPA.service;

import com.SPA.entity.Faculty;
import com.SPA.entity.Marks;
import com.SPA.entity.Subject;
import com.SPA.repository.FacultyRepository;
import com.SPA.repository.MarksRepository;
import com.SPA.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FacultyServiceImp implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private MarksRepository marksRepository;

    @Override
    public Faculty verifyFacultyLogin(String email, String password) {
        return facultyRepository.findByEmailAndPassword(email, password);
    }

    

    // Subject operations
    @Override
    public String addSubject(Subject subject) {
        subjectRepository.save(subject);
        return "Subject added successfully";
    }

    @Override
    public List<Subject> getSubjectsByFaculty(int facultyId) {
        return subjectRepository.findByFaculty(
            facultyRepository.findById(facultyId).orElse(null)
        );
    }

    @Override
    public String deleteSubject(int id) {
        subjectRepository.deleteById(id);
        return "Subject deleted successfully";
    }

    // Marks operations
    @Override
    public String addMarks(Marks marks) {
        marksRepository.save(marks);
        return "Marks added successfully";
    }

    @Override
    public String updateMarks(int id, int marksObtained) {
        Marks marks = marksRepository.findById(id).orElse(null);
        if (marks != null) {
            marks.setMarksObtained(marksObtained);
            marksRepository.save(marks);
            return "Marks updated successfully";
        }
        return "Marks record not found";
    }

    @Override
    public List<Marks> getMarksBySubject(int subjectId) {
        return marksRepository.findBySubject(
            subjectRepository.findById(subjectId).orElse(null)
        );
    }
}