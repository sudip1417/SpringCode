package com.nit.propertie;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/propertie/Application-Context.xml");
		
		Employee bean = context.getBean(Employee.class);
		System.out.println(bean);
		//bean.displayEmployeeDetails();
	}
}
