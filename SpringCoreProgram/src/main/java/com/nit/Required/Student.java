package com.nit.Required;

import org.springframework.beans.factory.annotation.Required;

public class Student {

	private int studentId;
	private String studentName;
	private String course;
	public Student() {
		super();
	}
	public int getStudentId() {
		return studentId;
	}
	
	@Required
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getStudentName() {
		return studentName;
	}
	@Required
	public void setStudentName(String studentName) {
		this.studentName = studentName;
	}
	public String getCourse() {
		return course;
	}
	@Required
	public void setCourse(String course) {
		this.course = course;
	}
	@Override
	public String toString() {
		return "Student [studentId=" + studentId + ", studentName=" + studentName + ", course=" + course + "]";
	}
	
	
	
	
}
