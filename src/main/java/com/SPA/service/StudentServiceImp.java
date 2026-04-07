package com.SPA.service;

import com.SPA.entity.Marks;
import com.SPA.entity.Student;
import com.SPA.entity.Subject;
import com.SPA.repository.MarksRepository;
import com.SPA.repository.StudentRepository;
import com.SPA.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImp implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private MarksRepository marksRepository;

    @Override
    public Student verifyStudentLogin(String email, String password) {
        return studentRepository.findByEmailAndPassword(email, password);
    }

    @Override
    public Student getStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Subject operations
    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    // Marks operations
    @Override
    public List<Marks> getMarksByStudent(int studentId) {
        return marksRepository.findByStudent(
            studentRepository.findById(studentId).orElse(null)
        );
    }
    
    
    //student login
    @Override
    public String studentRegistration(Student student)
    {
        studentRepository.save(student);
        return "Student Registered Successfully";
    }
}