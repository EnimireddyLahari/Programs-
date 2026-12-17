package com.inheritance;

public class Developer extends Employee {
	String programmingLang;
	String projectName;
	public Developer(int employeeiId,String employeeName,int salary,String programmingLang,
	String projectName)
	{
		super(employeeiId,employeeName,salary);
		this.programmingLang=programmingLang;
		this.projectName=projectName;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Programming Language:"+programmingLang);
		System.out.println("Project Name :"+projectName);
	}
	

	

}
