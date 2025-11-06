package IfElseAssignment;

import java.util.Scanner;

public class CheckoddEven_MainMethod {

	public static void main(String[] args) {
		
		System.out.println("Enter the Number");

		Scanner sc= new Scanner(System.in);
		int num= sc.nextInt();
		
		
		if(num%2==0)
		{
			System.out.println("Number is even ");
		}
		
		else
		{
			System.out.println("Number is odd");
		}
		
		
	}

}
