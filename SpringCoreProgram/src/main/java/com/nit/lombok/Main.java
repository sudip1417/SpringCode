package com.nit.lombok;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/lombok/Application-Context.xml");
		
		Student s = context.getBean("student", Student.class);
		
		System.out.println("Student Id : "+s.getStudentId());
		System.out.println("Student Name : "+s.getStudentName());
		
		System.out.println("Student Pincode : "+s.getAddress().getCity());
		System.out.println("State : "+s.getAddress().getState());
		System.out.println("Pincode : "+s.getAddress().getPinCode());
	}
}
