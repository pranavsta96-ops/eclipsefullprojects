package day9;

import java.util.Arrays;

public class Mutable_Immutable {

	public static void main(String[] args) {

		/*
		 * int a[]= {20,30,50,10}; int b[]= a;
		 * 
		 * System.out.println(Arrays.toString(a));
		 * 
		 * Arrays.sort(a); //mutable
		 * 
		 * System.out.println("After sorting the array:"+ Arrays.toString(a));
		 */
		
		//String- Immutable- cannot be change 
		
		/*
		 * String s= "Welcome";
		 * 
		 * s.concat("java");
		 * 
		 * System.out.println(s);
		 */
		
		//StringBuffer-Mutable can be change 
		
		StringBuffer s = new StringBuffer("Welcome ");
		
	     s.append("to Java");
	     
	     System.out.println(s);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
