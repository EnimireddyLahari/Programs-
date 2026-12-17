package com.inheritance;

public class Employee {
	private int employeeiId;
	private String employeeName;
	private int salary;
	public Employee(int employeeiId,String employeeName,int salary)
	{
		this.employeeiId=employeeiId;
		this.employeeName=employeeName;
		this.salary=salary;
	}
	public int getEmployeeiId() {
		return employeeiId;
	}
	public void setEmployeeiId(int employeeiId) {
		this.employeeiId = employeeiId;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public void displayDetails()
	{
		System.out.println("Employee ID:"+employeeiId);
		System.out.println("Employee Name:"+employeeName);
		System.out.println("Salary :"+salary);
	}
	
	

}

