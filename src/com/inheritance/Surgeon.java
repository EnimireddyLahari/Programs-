package com.inheritance;

public class Surgeon extends Hospital{
	String surgeryyType;
	int yearsOfExperience;
	public Surgeon(int doctorId,String doctorName,
	String specialization,String surgeryyType,
	int yearsOfExperience)
	{
		super(doctorId,doctorName,specialization);
		
		this.surgeryyType=surgeryyType;
		this.yearsOfExperience=yearsOfExperience;
	}
	public void displayDetails() 
	{
		super.displayDetails();
		
		System.out.println("surgeryy Type:"+surgeryyType);
		System.out.println("years Of Experience:"+yearsOfExperience);
		
	}
	public static void main(String[] args) {
		Surgeon sg=new Surgeon(101, "Ravi", "Cardiologist","heart",10);
		sg.displayDetails();
	}
	
	
}
