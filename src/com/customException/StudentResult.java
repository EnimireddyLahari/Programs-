package com.customException;
class InvalidMarksException extends Exception{
	public InvalidMarksException(String msg)
	{
		super(msg);
	}
}
class FailException extends Exception {
    public FailException(String msg) {
        super(msg);
    }
}
public class StudentResult {
	 int studentId;
	String studentName;
	int marks1;
	int marks2;
	 int marks3;
	public StudentResult(int studentId,String studentName,int marks1,int marks2,int marks3)
	{
		this.studentId=studentId;
		this.studentName=studentName;
		this.marks1=marks1;
		this.marks2=marks2;
		this.marks3=marks3;
	}
	public  void validMarks() throws InvalidMarksException
	{
		if(marks1 < 0 || marks1 > 100 || marks2 < 0 || marks2 > 100 || marks3 < 0 || marks3 > 100 )
		{
			throw new InvalidMarksException("invalid marks!plz enter valid marks in between 0 to 100");
			
		}
		System.out.println("valid marks");
	}
	public  int calculateTotal()
	{
	
		int totalmarks=marks1+marks2+marks3;
		return totalmarks;
	}
	public  void calculatePercentage()
	{
		int total=calculateTotal();
		double per=(total/300.0)*100;
		System.out.println("Percentatge:"+per);
		
	}
	public  void checkResult() throws FailException
	{
		if(marks1<35 || marks2 < 35 || marks3 <35)
		{
			
			throw new FailException("Student failed in one or more subjects!");
		}
		
		System.out.println("Result: Pass");
	}
	public void displayDetails() {

        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);

        System.out.println("Marks: " + marks1 + ", "
                + marks2 + ", " + marks3);
    }


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StudentResult s=new	StudentResult( 101,"Ravi",80,75,90);
//		StudentResult s1=new	StudentResult( 102,"kumar",80,25,90);
//		StudentResult s2=new	StudentResult( 103,"Ravi",80,120,90);
		
		try {	
			
			s.displayDetails();
			s.validMarks();
			s.checkResult();	
			s.calculatePercentage();
			System.out.println("\nTotal Marks: " +s.calculateTotal());
//			System.out.println();
//			s1.displayDetails();
//			s1.calculatePercentage();
//			s1.validMarks();
//			s1.checkResult();	
//			System.out.println("\nTotal Marks: " +s1.calculateTotal());
//			System.out.println();
//			s2.displayDetails();
//			s2.calculatePercentage();
//			s2.validMarks();
//			s2.checkResult();	
//			System.out.println("\nTotal Marks: " +s2.calculateTotal());
//			s2.calculatePercentage();
		}catch(InvalidMarksException e){
			System.out.println(e.getMessage());
		}
		catch(FailException e1)
		{
			System.out.println(e1.getMessage());
		}
		
		
		


	}

}
