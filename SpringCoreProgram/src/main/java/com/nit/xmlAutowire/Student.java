package com.nit.xmlAutowire;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {

	private int studentId;
	private String studentName;
	@Autowired
	private Address address;
	public Student() {
		super();
	}
	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Student Id : "+studentId);
		System.out.println("Student name : "+studentName);
		address.displayAddress();
	}
}
