package com.SPA.repository;

import com.SPA.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    List<Subject> findByFaculty_Id(int facultyId);
}