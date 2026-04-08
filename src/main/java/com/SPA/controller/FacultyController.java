package com.SPA.controller;

import com.SPA.entity.Faculty;
import com.SPA.entity.Marks;
import com.SPA.entity.Subject;
import com.SPA.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/faculty")
@CrossOrigin("*")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @GetMapping("/")
    public String home() {
        return "Faculty Home";
    }

    @PostMapping("/login")
    public ResponseEntity<?> verifyFacultyLogin(@RequestBody Faculty faculty) {
        try {
            Faculty f = facultyService.verifyFacultyLogin(faculty.getEmail(), faculty.getPassword());

            if (f != null) {
                return ResponseEntity.status(200).body(f);
            } else {
                return ResponseEntity.status(401).body("Login Invalid");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Internal Server Error");
        }
    }

    @PostMapping("/addSubject")
    public ResponseEntity<?> addSubject(@RequestBody Subject subject) {
        try {
            String op = facultyService.addSubject(subject);
            return ResponseEntity.ok(op);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error Adding Subject");
        }
    }

    @GetMapping("/getSubjects/{facultyId}")
    public ResponseEntity<?> getSubjectsByFaculty(@PathVariable int facultyId) {
        try {
            List<Subject> sub = facultyService.getSubjectsByFaculty(facultyId);
            return ResponseEntity.ok(sub);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error Fetching Subjects");
        }
    }

    @DeleteMapping("/deleteSubject/{id}")
    public ResponseEntity<String> deleteSubject(@PathVariable int id) {
        try {
            String op = facultyService.deleteSubject(id);
            return ResponseEntity.ok(op);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error Deleting Subject");
        }
    }

    @PostMapping("/addMarks")
    public ResponseEntity<?> addMarks(@RequestBody Marks marks) {
        try {
            String op = facultyService.addMarks(marks);
            return ResponseEntity.ok(op);
        } catch (Exception e) {
            e.printStackTrace();   // 👈 ADD THIS
            return ResponseEntity.status(500).body("Error Adding Marks");
        }
    }

    @PutMapping("/updateMarks/{id}")
    public ResponseEntity<?> updateMarks(@PathVariable int id, @RequestParam int marksObtained) {
        try {
            String op = facultyService.updateMarks(id, marksObtained);
            return ResponseEntity.ok(op);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error Updating Marks");
        }
    }

    @GetMapping("/getMarksBySubject/{subjectId}")
    public ResponseEntity<?> getMarksBySubject(@PathVariable int subjectId) {
        try {
            List<Marks> marks = facultyService.getMarksBySubject(subjectId);
            return ResponseEntity.ok(marks);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(500).body("Error Fetching Marks");
        }
    }
}