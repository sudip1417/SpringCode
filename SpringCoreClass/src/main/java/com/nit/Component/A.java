package com.nit.Component;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component("First")
@Data
@PropertySource("classpath:com/nit/Component/application.properties")
public class A {

	@Value("${a}")
	int a;
	
	@Autowired
	private B b;
	static {
		System.out.println("A class static block execute");
	}
	
	public A()
	{
		System.out.println("A class object created!");
		System.out.println("Okkkkk");
	}
	
	public void display()
	{
		System.out.println(this.a);
		b.display();
		
	}
	
}
