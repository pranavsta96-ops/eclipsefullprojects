package day9;

import java.util.Arrays;

public class String_Reverse {

	public static void main(String[] args) {

		/*
		 * //Method-1 - length(), charAT()
		 * 
		 * String s= "selenium";
		 * 
		 * String rev= "";
		 * 
		 * for(int i=s.length()-1;i>=0;i--) 
		 * { 
		 * rev= rev+s.charAt(i);
		 *  }
		 * 
		 * System.out.println(rev);
		 */
		
		//Method-2 By Converting String to Char Array 
		
		/*
		 * String s ="welcome";
		 * 
		 * String rev= "";
		 * 
		 * char a[]= s.toCharArray();
		 * 
		 * System.out.println(Arrays.toString(a));
		 * 
		 * for(int i= a.length-1;i>=0;i--) 
		 * {
		 *  rev= rev+a[i]; 
		 *  }
		 * 
		 * System.out.println(rev);
		 */
		
		//Method-3 Using String Buffer 
		
		/*
		 * StringBuffer s = new StringBuffer("Welcome");
		 * 
		 * System.out.println(s.reverse());
		 */
		
		
		//Method-4 Using String Builder
		
		StringBuilder s = new StringBuilder("Pranav");
		
		System.out.println(s.reverse());
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
