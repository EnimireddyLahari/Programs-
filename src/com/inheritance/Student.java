package com.inheritance;

public class Student {
	int id;
	String name;
	public Student(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	public boolean equals(Object obj)
	{
		if(this==obj)
		{
			return true;
		}
		if(obj instanceof Student)
			
		{
			Student s1=(Student)obj;
			return this.id==s1.id && this.name.equals(s1);
		}
		return false;
	}
	public String toString()
	{
		return "sid :"+id+" "+ "sname: "+name;
	}

	

}
