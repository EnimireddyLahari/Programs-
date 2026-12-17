package com.Strings;

import java.util.Arrays;

public class ReverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="i am a java developer";
        String s[]=st.split(" ");
        String rev="";
        System.out.println(Arrays.toString(s));
        for(int i=0;i<s.length;i++)
            {
                StringBuffer sb=new StringBuffer(s[i]); 
                sb.reverse();
                System.out.print(sb+" ");
            }
        

	}

}
