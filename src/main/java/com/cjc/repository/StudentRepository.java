package com.cjc.repository;

import java.util.List;

import com.cjc.model.Student;



public interface StudentRepository {
     public void saveStudent(Student student);
     
     public List<Student> getAllStudents();

	public List<Student> deleteStudent(int id);

	public Student editStudent(int id);

	public List<Student> updateStudent(Student student);
}
