package com.nit.Component;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/Component/Application-Context.xml");
		
		Employee bean = context.getBean("emp", Employee.class);
		
		bean.setEmployeeId(505);
		bean.setEmployeeName("Rahul");
		bean.setSalary(123400);
		
		bean.displayEmployeeDetaills();
		
	}
}
