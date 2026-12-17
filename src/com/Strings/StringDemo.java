package com.Strings;

import java.util.Arrays;

public class StringDemo {

	public static void main(String[] args) {
		String s="core java";
		String s1="java";
		String str=new String("java");
		String s3="Java";
		String s4=new String("developer");
		System.out.println(s.length());
		System.out.println(s.charAt(3));
		System.out.println(s.substring(5));
		System.out.println(s.substring(2,6));
		System.out.println(s.equals(s1));
		System.out.println(s3.equalsIgnoreCase(s1));
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.compareToIgnoreCase(s3));
		System.out.println(s.contains("ja"));
		System.out.println(s4.startsWith("de"));
		System.out.println(s.endsWith("va"));
		System.out.println(s4.indexOf('v'));
		System.out.println(s4.indexOf("dev"));
		System.out.println(s.toUpperCase());
		System.out.println(s3.toLowerCase());
		String s5="    welcome     ";
		System.out.println(s5.trim());
		System.out.println(s5.strip());
		String s6=" ";
		System.out.println(s6.isEmpty());
		System.out.println(s6.isBlank());
		System.out.println(s3.concat("developer"));
		String s7="welcome to java world";
		String[] s8=s7.split("");
		System.out.println(Arrays.toString(s8));
		System.out.println(Arrays.toString(s7.split("o")));
		System.out.println(s7.toCharArray());
		System.out.println(s1==str.intern());
		System.out.println(s7.hashCode());
		System.out.println(s7.subSequence(3,6));
		System.out.println(s7.toString());
		
		
	}

}
