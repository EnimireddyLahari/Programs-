package com.Strings;

import java.util.Arrays;

public class CountUpperLowerDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="Java5!s&Su6p%eR";
		String[] c=st.split("");
		System.out.println(Arrays.toString(c));
		int upper=0;
		int lower=0;
		int spe=0;
		int digit=0;
		for(int i=0;i<c.length;i++)
		{
			char ch=c[i].charAt(0);
			if(ch >='A' && ch<='Z')
			{
				upper++;
			}
			else if(ch >='a'&& ch<='z')
			{
				lower++;
			}
			else if(ch >='0' && ch<='9')
			{
				digit++;
			}
			else
			{
				spe++;
			}
		}
		System.out.println("upper:"+upper);
		System.out.println("lower:"+lower);
		System.out.println("specail:"+spe);
		System.out.println("digit:"+digit);

	}

	
}
