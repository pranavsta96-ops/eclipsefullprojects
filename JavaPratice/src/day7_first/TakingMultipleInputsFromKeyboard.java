package day7_first;

import java.util.Scanner;

public class TakingMultipleInputsFromKeyboard {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter first number");
		
		int num1=sc.nextInt();
		
		System.out.println("Enter the second Number");
		
		int num2=sc.nextInt();
	
		
		System.out.println("Sum of the numbers:"+ (num1+num2));
	}

}
