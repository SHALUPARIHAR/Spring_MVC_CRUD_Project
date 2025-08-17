package com.cjc.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.DynamicUpdate;

@DynamicUpdate
@Entity
@Table(name="STUDENT_DTLS")
public class Student {

   @Id
   @Column(name="STUDENT_ID")
   @GeneratedValue
   private int id;
   @Column(name="STUDENT_NAME")
   private String name;
   @Column(name="STUDENT_ADDRESS")
   private String address;
   @Column(name="STUDENT_EMAIL")
   private String email;
   @Column(name="CONTACT_NO")
   private String contactNo;
   @Column(name="GENDER")
   private String gender;
   
   
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
public String getContactNo() {
	return contactNo;
}
public void setContactNo(String contactNo) {
	this.contactNo = contactNo;
}
public String getGender() {
	return gender;
}
public void setGender(String gender) {
	this.gender = gender;
}
   
   
}
