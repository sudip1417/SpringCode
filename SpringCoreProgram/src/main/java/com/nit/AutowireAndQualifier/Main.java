package com.nit.AutowireAndQualifier;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		 ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/AutowireAndQualifier/Application-Context.xml");
		 PaymentService bean = context.getBean("pay",PaymentService.class);
             
		 bean.processPayment(40000);
	}

}
