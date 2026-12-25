package com.nit.propertie;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component

public class Employee {

	@Value("${employee.id}")
	private	int id;
	
	@Value("${employee.name}")
	private String name;
	
	@Value("${employee.department}")
	private String department;
	
	@Value("${employee.salary}")
	private double salary;
	
	@Value("${employee.location}")
	private String location;
	
	public void displayEmployeeDetails()
	{
		System.out.println("Employee Id : "+id);
		System.out.println("Employee Name : "+name);
		System.out.println("Department : "+department);
		System.out.println("Salary: "+salary);
		System.out.println("Location : "+location);
	}
}
