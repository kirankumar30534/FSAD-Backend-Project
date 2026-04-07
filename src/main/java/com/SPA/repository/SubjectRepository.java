package com.SPA.repository;

import com.SPA.entity.Subject;
import com.SPA.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
    List<Subject> findByFaculty(Faculty faculty);
}