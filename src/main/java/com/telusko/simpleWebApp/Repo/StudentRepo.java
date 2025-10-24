package com.telusko.simpleWebApp.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.telusko.simpleWebApp.Entity.Student;

public interface StudentRepo extends JpaRepository<Student,Integer> {
	
	}
	
