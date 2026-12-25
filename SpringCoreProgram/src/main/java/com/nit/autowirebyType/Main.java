package com.nit.autowirebyType;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
            new ClassPathXmlApplicationContext(
                "com/nit/autowirebyType/Application-Context.xml");

        Employee bean = context.getBean("employee", Employee.class);

        bean.displayEmployee();
    }
}