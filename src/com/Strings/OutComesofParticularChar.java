package com.Strings;

public class OutComesofParticularChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="programming";
		int count=0;
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='g')
			{
				count++;
			}
			
		}
		System.out.println(count);

	}

}
