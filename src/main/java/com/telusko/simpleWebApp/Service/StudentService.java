package com.telusko.simpleWebApp.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.telusko.simpleWebApp.Entity.Student;
import com.telusko.simpleWebApp.Repo.StudentRepo;
@Service
public class StudentService {
	
	@Autowired
	private StudentRepo studentRepo;
	
	public Student savedetails(Student student)
	{
		return studentRepo.save(student);
		
	}
	//public List<Student> getAlldetails()
	//{
		// studentRepo.findAll();
	//}
//	public Optional<Student> getStudentdetailsByID(int id)
//	{
//		return studentRepo.findById(id);
////				.orElse(null);
//		
//	}
	


    public Student getStudentById(int id) {
        return studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }
}
