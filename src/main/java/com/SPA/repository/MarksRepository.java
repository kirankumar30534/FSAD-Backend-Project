package com.SPA.repository;

import com.SPA.entity.Marks;
import com.SPA.entity.Student;
import com.SPA.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MarksRepository extends JpaRepository<Marks, Integer> {
    List<Marks> findByStudent(Student student);
    List<Marks> findBySubject(Subject subject);
    Marks findByStudentAndSubject(Student student, Subject subject);
}