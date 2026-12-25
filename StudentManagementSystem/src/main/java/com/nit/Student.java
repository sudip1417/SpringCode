package com.nit;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	private int studentId;
	private String studentName;
	private Set<String> subjects;
	private List<String> skills;
	private Map<String, Integer> subjectMarks;
	private String[] hobbies;
	public Student() {
		super();
	}
	
	
	
	public Student(int studentId, String studentName) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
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
	public Set<String> getSubjects() {
		return subjects;
	}
	public void setSubjects(Set<String> subjects) {
		this.subjects = subjects;
	}
	public List<String> getSkills() {
		return skills;
	}
	public void setSkills(List<String> skills) {
		this.skills = skills;
	}
	public Map<String, Integer> getSubjectMarks() {
		return subjectMarks;
	}
	public void setSubjectMarks(Map<String, Integer> subjectMarks) {
		this.subjectMarks = subjectMarks;
	}
	public String[] getHobbies() {
		return hobbies;
	}
	public void setHobbies(String[] hobbies) {
		this.hobbies = hobbies;
	}
	
	public void displayStudentDetails()
	{
		System.out.println("Student ID : "+studentId);
		System.out.println("Student Name : "+studentName);
		
		System.out.println("Subjects : "+subjects);
		System.out.println("Skills : "+skills);
		System.out.println("Subject Name : "+subjectMarks);
		System.out.println("Hobbies : "+hobbies);
	}
	
}
