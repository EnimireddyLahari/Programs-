package com.customException;

public class StudentAttendance {
	public static void attendance(int attendance) throws InsufficientAttendanceException
	{
		if(attendance <75)
		{
			throw new InsufficientAttendanceException("your attendance is low please improve ur attendance");
		}
		System.out.println("your attendance is good");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			attendance(75);
		}
		catch(InsufficientAttendanceException e)
		{
			System.out.println(e.getMessage());
		}
System.out.println("program finished");
	}

}
