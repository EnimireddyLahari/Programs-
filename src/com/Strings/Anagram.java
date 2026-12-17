package com.Strings;

import java.util.*;
import java.util.Scanner;


 class Anagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a string:");
		Scanner sc=new Scanner(System.in);
		String stri=sc.next();
		System.out.println("enter second string:");
		String stri1=sc.next();
		
		String s=stri.toLowerCase();
		String s1=stri1.toLowerCase();
		String[] st=s.split("");
		String[] st1=s1.split("");
		String emp1="";
		String emp2="";
		System.out.println(Arrays.toString(st));
		System.out.println(Arrays.toString(st1));
		if(s.length()!=s1.length())
		{
			System.out.println("not an anagram");
			return;
		}
		else
		{
			
			for(char c='a';c<='z';c++)
			{
				for(int i=0;i<s.length();i++)
				{
					if(s.charAt(i)==c)
					{
						emp1=emp1+c;
					}
					if(s1.charAt(i)==c)
					{
						emp2=emp2+c;
						
					}
				}
			}
			
			
				
		}
		System.out.println(emp1);
		System.out.println(emp2);
		if(emp1.equals(emp2))
		{
			System.out.println("anagram");
		}
		else
		{
			System.out.println("not an anagram");
		}
		
	
		}
	}


