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
    public String home()
    {
    	return "Faculty Home";
    }

    @PostMapping("/login")
    public ResponseEntity<?> verifyFacultyLogin(@RequestBody Faculty faculty)
    {
        try
        {
            Faculty f = facultyService.verifyFacultyLogin(faculty.getEmail(), faculty.getPassword());

            if(f != null)
            {
                return ResponseEntity.status(200).body(f);
            }
            else
            {
                return ResponseEntity.status(401).body("Login Invalid");
            }
        }
        catch(Exception e)
        {
            return ResponseEntity.status(500).body("Internal Server Error");
        }
    }

    // Subject
    @PostMapping("/addSubject")
    public ResponseEntity<?> addSubject(@RequestBody Subject subject) {
    	
    	try 
    	{
    		String op = facultyService.addSubject(subject);
    		return ResponseEntity.ok(op);
			
		} 
    	catch (Exception e) 
    	{
    		return ResponseEntity.status(500).body("Error Adding Subject");
    		
		}
    }

    @GetMapping("/getSubjects/{facultyId}")
    public ResponseEntity<?> getSubjectsByFaculty(@PathVariable int facultyId) {
    	
    	try 
    	{
    		List<Subject> sub = facultyService.getSubjectsByFaculty(facultyId);
        	
        	if(sub.size()==0)
        		return ResponseEntity.status(204).body("No Subjects Found");
        	
        	return ResponseEntity.ok(sub);
			
		} 
    	catch (Exception e) 
    	{
    		return ResponseEntity.status(500).body("Error Fetching Subjects");
		}
    		
    }

    @DeleteMapping("/deleteSubject/{id}")
    public ResponseEntity<String> deleteSubject(@PathVariable int id) {
    	
    	try 
    	{
    		String op = facultyService.deleteSubject(id);
    		return ResponseEntity.ok(op);
			
		} 
    	catch (Exception e) 
    	{
    		return ResponseEntity.status(500).body("Error Deleting Subject");}
    }

    @PutMapping("/updateMarks/{id}")
    public ResponseEntity<?> updateMarks(@PathVariable int id,@RequestParam int marksObtained)
    {
        try
        {
            String op = facultyService.updateMarks(id, marksObtained);
            return ResponseEntity.ok(op);
        }
        catch (Exception e)
        {
            return ResponseEntity.status(500).body("Error Updating Marks");
        }
    }

    @GetMapping("/getMarksBySubject/{subjectId}")
    public ResponseEntity<?> getMarksBySubject(@PathVariable int subjectId)
    {
        try
        {
            List<Marks> marks = facultyService.getMarksBySubject(subjectId);

            if(marks.size() == 0)
                return ResponseEntity.status(204).body("No Marks Found");

            return ResponseEntity.ok(marks);
        }
        catch (Exception e)
        {
            return ResponseEntity.status(500).body("Error Fetching Marks");
        }
    }
}