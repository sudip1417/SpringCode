package com.nit.autowire;

public class Department {

	private int departmentId;
	private String departmentName;
	public Department() {
		super();
	}
	
	
	
	
	public int getDepartmentId() {
		return departmentId;
	}




	public void setDepartmentId(int departmentId) {
		this.departmentId = departmentId;
	}




	public String getDepartmentName() {
		return departmentName;
	}




	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}




	public void displayDepartmentDetails()
	{
		System.out.println("Department Id: "+departmentId);
		System.out.println("Department Name: "+departmentName);
	}
}
