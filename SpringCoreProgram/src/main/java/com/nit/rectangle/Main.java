package com.nit.rectangle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/rectangle/Rectangle");
		Rectangle bean = context.getBean("rec", Rectangle.class);
		System.out.println(bean);
		
		Rectangle bean1 = context.getBean("rec1", Rectangle.class);
	}
}
