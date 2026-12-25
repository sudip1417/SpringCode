package com.nit.propertie2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ProductApp {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext("com.nit.propertie2");
		Product bean = context.getBean(Product.class);
		bean.dispalyProductDetails();
	}
}
