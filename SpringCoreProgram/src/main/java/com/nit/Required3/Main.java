package com.nit.Required3;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("como/nit/Required3/Application-Context.xml");
		Car car = context.getBean("car", Car.class );
		System.out.println(car);
	}
}
