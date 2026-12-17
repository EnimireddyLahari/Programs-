package com.Strings;

import java.util.Scanner;

public class FreqString1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			System.out.println("enter a string:");
			Scanner sc=new Scanner(System.in);
			String s=sc.nextLine();
			String[] st=s.split("");

for(int i=0; i<s.length(); i++)
{
    int count = 0;
    boolean found = false;

    for(int k=0; k<i; k++)
    {
        if(s.charAt(i) == s.charAt(k))
        {
            found = true;
            break;
        }
    }

    if(!found)
    {
        for(int j=0; j<s.length(); j++)
        {
            if(s.charAt(i) == s.charAt(j))
            {
                count++;
            }
        }

        System.out.println(s.charAt(i) + " - " + count);
    }
}
}
}


