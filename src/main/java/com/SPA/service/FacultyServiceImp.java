package com.SPA.service;

import com.SPA.entity.Faculty;
import com.SPA.entity.Marks;
import com.SPA.entity.Student;
import com.SPA.entity.Subject;
import com.SPA.repository.FacultyRepository;
import com.SPA.repository.MarksRepository;
import com.SPA.repository.StudentRepository;
import com.SPA.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FacultyServiceImp implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private MarksRepository marksRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Faculty verifyFacultyLogin(String email, String password) {
        return facultyRepository.findByEmailAndPassword(email, password);
    }

    @Override
    public String addSubject(Subject subject) {
        subjectRepository.save(subject);
        return "Subject Added Successfully";
    }

    @Override
    public List<Subject> getSubjectsByFaculty(int facultyId) {
        return subjectRepository.findByFaculty_Id(facultyId);
    }

    @Override
    public String deleteSubject(int id) {
        subjectRepository.deleteById(id);
        return "Subject Deleted Successfully";
    }

    @Override
    public String addMarks(Marks marks) {
        int studentId = marks.getStudent().getId();
        int subjectId = marks.getSubject().getId();

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new RuntimeException("Subject not found"));

        marks.setStudent(student);
        marks.setSubject(subject);

        marksRepository.save(marks);
        return "Marks Added Successfully";
    }

    @Override
    public String updateMarks(int id, int marksObtained) {
        Optional<Marks> optionalMarks = marksRepository.findById(id);

        if (optionalMarks.isPresent()) {
            Marks marks = optionalMarks.get();
            marks.setMarksObtained(marksObtained);
            marksRepository.save(marks);
            return "Marks Updated Successfully";
        } else {
            return "Marks ID Not Found";
        }
    }

    @Override
    public List<Marks> getMarksBySubject(int subjectId) {
        return marksRepository.findBySubject_Id(subjectId);
    }
}