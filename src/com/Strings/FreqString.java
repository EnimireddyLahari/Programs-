package com.Strings;

import java.util.Scanner;

public class FreqString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a string:");
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		String[] st=s.split("");
		for(char c='a';c<='z';c++)
		{
			int count=0;
			for(int j=0;j<s.length();j++)
			{
				if(s.charAt(j)==c)
				{
					count++;
					
				}
				
				
			}
			if(count>0)
			{
				System.out.println(c + " - " + count);
				
			}
		
		}
	
		
	}

}
