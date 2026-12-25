package com.nit.Component;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("2nd")
public class B {

	@Value("${c}")
	int c;
	static {
		System.out.println("B class static block execute");
	}
	
	public B()
	{
		System.out.println("B class object created!");
	}
	public void display()
	{
		System.out.println(this.c);
	}
}
