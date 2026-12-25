package com.nit.autowire;

public class Employee {

	private int employeeId;
	private String employeeName;
	private Department department;
	
	public Employee() {
		super();
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	
	public void displayEmployeeDetails()
	{
		System.out.println("Employee Id: "+employeeId);
		System.out.println("Employee Name: "+employeeName);
		
		System.out.println("Department Details");
		department.displayDepartmentDetails();
	}
}
