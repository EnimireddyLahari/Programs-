package com.inheritance;

public class Tester extends Employee {
	String testingTool;
	String automationtype;
	public Tester(int employeeiId,String employeeName,int salary,String testingTool,String automationtype)
	{
		super(employeeiId,employeeName,salary);
		this.testingTool=testingTool;
		this.automationtype=automationtype;
	}
	public void displayDetails()
	{
		super.displayDetails();
		System.out.println("Testing Tool:"+testingTool);
		System.out.println("Automation type:"+automationtype);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("-------Developer Details--------");
		Developer dp=new Developer(201,"Anjali",65000,"java","online banking System");
		dp.displayDetails();
		System.out.println("-------Tester Details--------");
		Tester ts=new Tester(202,"kiran",55000,"selenium","Hybrid Framewrok");
		ts.displayDetails();
		

	}

}
