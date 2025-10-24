package com.telusko.simpleWebApp.Entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="Student_1")


public class Student {

	@Id
	@Column(name="ID")
	@GeneratedValue
	private int id;
	
	@Column(name="ST_MARK")
	private int st_mark;
	
	@Column(name="NAME")
	private String name;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public int getSt_mark() {
		return st_mark;
	}


	public void setSt_mark(int st_mark) {
		this.st_mark = st_mark;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Student(int id, int st_mark, String name) {
		super();
		this.id = id;
		this.st_mark = st_mark;
		this.name = name;
	}


	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
}
