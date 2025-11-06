package JavaForLoopAssignment;

import java.util.Scanner;

public class FactorialNumber {

	public static void main(String[] args) {

		//Factorial Numbers using scanner class
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your Number: ");
	
		int factorial = 1;
		int i=1;
		
		int number = sc.nextInt();
		while(i<=number)
		{
			factorial= factorial*i;
			i++;

			
		}
		
		System.out.println("Factorial of "+ number+" is: "+ factorial);
		
	}

}
