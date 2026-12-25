package com.nit.Component2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/Component2/Application-Context.xml");
		
		Product p1 = context.getBean(Product.class);
		p1.setProductId(201);
		p1.setProductname("Keyword");
		p1.setPrice(1500);
		p1.setQuantity(3);
		
		p1.displayProductDetails();
		
	}
}
