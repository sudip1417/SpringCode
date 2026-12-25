package com.nit.Component;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.nit.Component");
		
		A bean = context.getBean("First", A.class);
		bean.display();
		
		B bean2 = context.getBean("2nd", B.class);
		bean2.display();
	}
}
