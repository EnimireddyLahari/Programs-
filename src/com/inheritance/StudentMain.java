package com.inheritance;
import java.util.Scanner;
public class StudentMain {
	static Student st[]=new Student[3];
	static int index=0;
	static Scanner sc=new Scanner(System.in);
	public static void checkObj(Student s)
	{
		boolean found=true;
		for(int i=0;i<index;i++)
		{
			if(s.equals(st[i])) {
				found=false;
				break;
				
			}
		}
		if(found)
		{
			st[index++]=s;
			System.out.println("student added successfully");
		}
		else
		{
			System.out.println("already existed");
		}
		
	}
	public static void addStudent()
	{
		System.out.println("enter student id:");
		int id=sc.nextInt();
		
		System.out.println("Enter student name:");
		String name=sc.next();
		Student s=new Student(id,name);
		checkObj(s);
	}
	public static void viewStudent()
	{
		for(int i=0;i<index;i++)
		{
			System.out.println(st[i]);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		while(true)
		{
			System.out.println("1.addstudent \n 2.exit \n 3.view student");
			System.out.println("enter choice:");
			int ch=sc.nextInt();
			switch(ch)
			{
			case 1:
				addStudent();
				break;
			case 2:
				System.out.println("exit success");
				return;
			case 3:
				viewStudent();
				
			default:
				System.out.println("plz enter valid choice");
			}
		}
		/*
		 * for(int i=0;i<st.length;i++) { System.out.println("enter student id:"); int
		 * id=sc.nextInt(); System.out.println("enter srudent name:"); String
		 * name=sc.next(); Student s=new Student(id,name); st[i]=s;
		 * System.out.println("student added succesfully"); }
		 */
		
		/*
		 * for(Student std:st)
		 * 
		 * { System.out.println(std); }
		 */
	}

}
