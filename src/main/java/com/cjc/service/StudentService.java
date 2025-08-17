package com.cjc.service;

import java.util.List;

import com.cjc.model.Student;

public interface StudentService {
     
	public void saveStudent(Student student);
		
	public boolean loginCheck(String username,String password);
	
	public List<Student> getAllStudents();
	
	public List<Student> deleteStudent(int id);

	public Student editStudent(int id);

	public List<Student> updateStudent(Student student);
}
