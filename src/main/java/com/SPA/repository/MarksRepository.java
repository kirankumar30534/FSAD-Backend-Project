package com.SPA.repository;

import com.SPA.entity.Marks;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MarksRepository extends JpaRepository<Marks, Integer> {
    List<Marks> findByStudent_Id(int studentId);
    List<Marks> findBySubject_Id(int subjectId);
}