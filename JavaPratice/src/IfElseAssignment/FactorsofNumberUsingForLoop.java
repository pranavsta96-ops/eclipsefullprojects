package IfElseAssignment;

import java.util.Scanner;

public class FactorsofNumberUsingForLoop {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your number");
		
		int number=sc.nextInt();
		
		System.out.println("Your Factors of "+ number+" are ");
		
		for(int i=1;i<=number;i++)
		{
			if(number%i==0)
	
			{
				System.out.println(i);
			}
		}
		sc.close();
	}

}
