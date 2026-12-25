package com.nit.Required2;

public class Student {

	private Course course;

	public Student(Course course) {
		super();
		this.course = course;
	}

	public void show() {
		System.out.println(course.getName());
	}
}
