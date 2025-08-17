package com.cjc.repository;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.cjc.model.Student;

@Repository
public class StudentRepositoryImpl implements StudentRepository{
      
	
	private SessionFactory sf;

	@Autowired
	public void setSf(SessionFactory sf) {
		this.sf = sf;
	}

	public void saveStudent(Student student) {
    	
  		//save Student in DB
  		Session session=sf.openSession();
  		Transaction tx=session.beginTransaction();
  		session.save(student);
  		tx.commit();
      }
	public List<Student> getAllStudents() {
		Session session = sf.openSession();
		String hql="from Student";
		Query query = session.createQuery(hql);
		List<Student> list=query.getResultList();

		return list;
	}
	
	public List<Student> deleteStudent(int id) {
		
		Session session = sf.openSession();
		Transaction tx = session.beginTransaction();
		String hql="delete from Student where id=:sid";
		Query query = session.createQuery(hql);
		query.setParameter("sid", id);
		
		query.executeUpdate();
		tx.commit();
		
		
		return getAllStudents();
	}
	
	public Student editStudent(int id) {
		Session session = sf.openSession();
		Student student = session.get(Student.class, id);
		return student;
	}
	
	public List<Student> updateStudent(Student student) {
		//update data in db
		Session session = sf.openSession();
		Transaction tx=session.beginTransaction();
		session.update(student);
		tx.commit();
		return getAllStudents();
	}
}
