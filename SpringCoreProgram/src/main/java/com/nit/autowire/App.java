package com.nit.autowire;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("com/nit/autowire/Application-Context.xml");
        
        Employee bean = context.getBean("emp", Employee.class);
        
        bean.displayEmployeeDetails();
    }
}
