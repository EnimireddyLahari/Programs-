package com.inheritance;

public class Hospital {
	private int doctorId;
	private String doctorName;
	private String specialization;
	public Hospital(int doctorId,String doctorName,
	String specialization)
	{
		this.doctorId=doctorId;
		this.doctorName=doctorName;
		this.specialization=specialization;
		
	}
	public int getdoctorId()
	{
		return doctorId;
	}
	public String doctorName()
	{
		return doctorName;
	}
	public String specialization()
	{
		return specialization;
	}
	public void setdoctorId(int doctorId )
	{
		this.doctorId=doctorId;
	}
	public void setdoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setspecialization(String specialization) {
        this.specialization = specialization;
    }
    public void displayDetails() {
        System.out.println("Doctor ID:" + doctorId);
        System.out.println("Doctor Name:" + doctorName);
        System.out.println("Specialization:" + specialization);
    }
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hospital h = new Hospital(101, "Ravi", "Cardiologist");

	        h.displayDetails();

	}

}
