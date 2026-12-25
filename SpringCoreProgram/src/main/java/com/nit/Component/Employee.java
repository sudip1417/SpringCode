package com.nit.Component;

import org.springframework.stereotype.Component;

import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@NoArgsConstructor
@Component
public class Employee {

	private int employeeId;
	private String employeeName;
	private double salary;
	
	void displayEmployeeDetaills()
	{
		System.out.println("Employee Id : "+employeeId);
		System.out.println("Employee Name : "+employeeName);
		System.out.println("Salary : "+salary);
	}
}
