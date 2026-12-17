package com.Strings;

import java.util.Arrays;

public class OddtoUpperEvenReverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="i am a developer";
		String s[]=st.split(" ");
		System.out.println(Arrays.toString(s));
		for(int i=0;i<s.length;i++)
		{
			if(i%2==0)
			{
				s[i]=s[i].toUpperCase();
				System.out.print(s[i]+" ");
			}
			else
			{
				StringBuffer sb=new StringBuffer(s[i]);
				sb.reverse();
				System.out.print(sb+" ");
			}
		}

	}

}
