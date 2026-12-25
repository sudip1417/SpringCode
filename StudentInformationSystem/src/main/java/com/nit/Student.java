package com.nit;

public class Student {
	private int studentId;
	private String studentName;
	private String course;
	private double fees;
	
	public Student() {
		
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

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public double getFees() {
		return fees;
	}

	public void setFees(double fees) {
		this.fees = fees;
	}

	public Student(int studentId, String studentName, String course, double fees) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.course = course;
		this.fees = fees;
	}

	public void displayStudentDetails() {
		System.out.println("Student Id : " + getStudentId());
		System.out.println("Student Name : " + getStudentName());
		System.out.println("Course : " + getCourse());
		System.out.println("Fees : " + getFees());
	}

}
