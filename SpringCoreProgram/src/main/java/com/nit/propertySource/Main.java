package com.nit.propertySource;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.nit.propertySource");
		
		Employee bean = context.getBean(Employee.class);
		System.out.println(bean);
	}
}
