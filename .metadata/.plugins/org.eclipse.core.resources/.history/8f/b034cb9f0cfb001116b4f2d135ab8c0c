package com.nit.Required;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/Required/Application-Context.xml");
        A a1 = context.getBean("a", A.class);
        System.out.println(a1);
        
        B b1 = context.getBean("b", B.class);
        System.out.println(b1);
        
        C c1 = context.getBean("c", C.class);
        System.out.println(c1);
        
	}
}
