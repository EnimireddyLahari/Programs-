package com.Strings;
import java.util.*;
public class LongestWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a string:");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[]str=s.split(" ");
		String longest="";
		for(int i=0;i<str.length;i++)
		{
			for(int j=1;j<str.length;j++)
			{
				int st=str[i].length();
				int st1=str[j].length();
				if(st >longest.length())
				{
					longest=str[i];
					
				}
			}
			
			
		}
		System.out.println(longest);

	}

}
