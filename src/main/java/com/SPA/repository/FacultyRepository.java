package com.SPA.repository;

import com.SPA.entity.Faculty;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FacultyRepository extends JpaRepository<Faculty, Integer> {
    Faculty findByEmailAndPassword(String email, String password);
}