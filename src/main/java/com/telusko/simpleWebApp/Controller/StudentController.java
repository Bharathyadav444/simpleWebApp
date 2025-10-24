package com.telusko.simpleWebApp.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.simpleWebApp.Entity.Student;
import com.telusko.simpleWebApp.Service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService studentService;
	@PostMapping("/addStudent")
	public Student postdetails(@RequestBody Student student)
	{
		return studentService.savedetails(student);
	}
	
	//@GetMapping("/getStudent")
//	public List<Student> getStudentdetails()
	//{
		//return studentService.getAlldetails();
		
	//}
	        
	
	
	@GetMapping("/getStudentByID/id/{id}")
	    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
	        Student student = studentService.getStudentById(id);
	        return ResponseEntity.ok(student);
	    }
		

	
		
		
		
	}
	
	


