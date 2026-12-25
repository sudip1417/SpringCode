package com.nit.collectionLifeCycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("com/nit/collectionLifeCycle/Application-Context.xml");
		Student bean = context.getBean("stu", Student.class);
		bean.displayDetsils();
		context.close();
	}
}
