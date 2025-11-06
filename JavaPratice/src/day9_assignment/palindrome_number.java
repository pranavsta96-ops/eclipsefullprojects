package day9_assignment;

import java.util.Scanner;

public class palindrome_number {

	public static void main(String[] args) {
		
		/*
		 * StringBuffer name= new StringBuffer ("welcome");
		 * 
		 * StringBuffer reversename= name.reverse();
		 * 
		 * if(reversename.equals(name)) { System.out.println("Name is Palindrone"); }
		 * 
		 * else { System.out.println("Name is not Palindrone"); }
		 */
		
		
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your String");
		
		String str= sc.next();
		String org_str= str;
		
		String rev= "";
		
		int len = str.length();
		
		for(int i= len-1; i>=0;i--)
		{
			rev= rev+str.charAt(i);
		}
		//System.out.println(rev);
		
		if(org_str.equals(rev))
		{
			System.out.println(org_str+" is a Palindrome String");
		
		}
		
		else
		{
			System.out.println(org_str+" is not Palindrome String");
		}
		
		
		
	
	}

}
