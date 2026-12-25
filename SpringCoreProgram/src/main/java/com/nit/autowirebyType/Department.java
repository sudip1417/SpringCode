package com.nit.autowirebyType;

public class Department {

    private String departmentName;
    private String location;

    public Department() {
        super();
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void displayDepartment() {

        System.out.println("Department Name: " + departmentName);
        System.out.println("Location: " + location);
    }
}