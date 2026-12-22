package com.Strings;

public class SpacesCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="java is easy";
		int count=0;
		for(int i=0;i<st.length();i++)
		{
			if(st.charAt(i)==' ') {
				
				count++;
			}
		}
		System.out.println(count);

	}

}
