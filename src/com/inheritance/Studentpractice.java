package com.inheritance;

public class Studentpractice {
	int stdid;
	String name;
	int marks;
	public Studentpractice(int stdid,
	String name,
	int marks)
	{
		this.stdid=stdid;
		this.name=name;
		this.marks=marks;
		
	}
	public void display()
	{
		System.out.println(stdid);
		System.out.println(name);
		System.out.println(marks);
	}
}	
	class CollegeStudent extends Studentpractice
	{

		String course;
		String collegeName;
		public CollegeStudent(int stdid, String name, int marks,String course,
		String collegeName) {
			super(stdid, name, marks);
			this.course=course;
			this.collegeName=collegeName;
		
			
		}
		public void display()
		{
			super.display();
			System.out.println(course);
			System.out.println(collegeName);
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
			CollegeStudent cs=new CollegeStudent(101,"ram",56,"java","kits");
			cs.display();

		}

}
