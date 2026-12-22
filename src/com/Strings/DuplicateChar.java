package com.Strings;

public class DuplicateChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="programming";
		for(int i=0;i<s.length();i++)
		{
			int count=0;
			for(int j=0;j<s.length();j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					count++;
				}
			}
			if(count>1)
			{
				if(s.indexOf(s.charAt(i))==i)
				{
					System.out.println(s.charAt(i));
					
				}
				
			}
		}
		

	}

}
