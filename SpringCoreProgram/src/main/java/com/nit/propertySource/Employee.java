package com.nit.propertySource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.ToString;

@Component
@ToString
@PropertySource("classpath:com/nit/propertySource/employee.properties")
public class Employee {

	@Value("${employeeId}")
	private int empId;
	
	@Value("${employeeName}")
	private String empName;
	
	@Value("${employeedepartment}")
	private String Department;
	
	@Value("${employeesalary}")
	private double salary;
	
}
