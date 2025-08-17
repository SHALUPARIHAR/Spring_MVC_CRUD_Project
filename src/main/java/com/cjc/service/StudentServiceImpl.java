package com.cjc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cjc.model.Student;
import com.cjc.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService{
    
	private StudentRepository repository;
	@Autowired
	public void setRepository(StudentRepository repository) {
		this.repository = repository;
	}

	public void saveStudent(Student student) {
		
		repository.saveStudent(student);
	}
	
	public boolean loginCheck(String username, String password) {
		if(username.equalsIgnoreCase("ADMIN")&& password.equalsIgnoreCase("Admin@123"))
		    return true;
		else
			return false;
		
	}
	public List<Student> getAllStudents() {
		return repository.getAllStudents();
	}
	
	public List<Student> deleteStudent(int id) {
		return repository.deleteStudent(id);
		
	}
	
	public Student editStudent(int id) {
		
		return repository.editStudent(id);
	}
	
	public List<Student> updateStudent(Student student) {
		
		return repository.updateStudent(student);
	}
	
	
}

