package com.Strings;
import java.util.Arrays;
import java.util.Scanner;
public class UniqueChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a string:");
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		String[] ch=s.split("");
		System.out.println(Arrays.toString(ch));
		String str="";
		for(int i=0;i<s.length();i++)
		{
			int count=0;
			for(int j=0;j<s.length();j++)
			{
				if(s.charAt(i) == s.charAt(j))
				{
					count++;
					break;
				}
			}
			if(count==0)
			{
				str=str+s.charAt(i);
			}
			
		}
		
		System.out.println(str);
	}
	

}
