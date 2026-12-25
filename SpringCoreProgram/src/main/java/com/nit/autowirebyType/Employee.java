package com.nit.autowirebyType;

public class Employee {

    private int employeeId;
    private String employeeName;
    private Department department;

    public Employee() {
        super();
    }

    public Employee(int employeeId, String employeeName, Department department) {
        super();

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    public void displayEmployee() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);

        department.displayDepartment();
    }
}