package day7_Second;

import java.util.Scanner;

public class TakingMultipleInputs {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter first number");
		
		int num1= sc.nextInt();
		
		System.out.println("Enter Second Number");
		
		int num2= sc.nextInt();
		
		System.out.println("Sum of Numbers are:"+ (num1 + num2));
		
	}

}
