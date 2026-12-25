package com.nit.collectionLifeCycle;

import java.util.List;
import java.util.Set;

public class Student {

	private int studentId;
	private String studentName;
	List<String> course;
	Set<String> skills;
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
	public List<String> getCourse() {
		return course;
	}
	public void setCourse(List<String> course) {
		this.course = course;
	}
	public Set<String> getSkills() {
		return skills;
	}
	public void setSkills(Set<String> skills) {
		this.skills = skills;
	}
	
	public void init()
	{
		System.out.println( "Student bean initialized successfully.");
	}
	public void displayDetsils()
	{
		System.out.println("Student ID : "+studentId);
		System.out.println("Stsudent Name : "+studentName);
		System.out.println("Course : "+course);
		System.out.println("Skills : "+skills);
	}
	public void destroy()
	{
		System.out.println("Student bean destroyed successfully.");
	}
}
