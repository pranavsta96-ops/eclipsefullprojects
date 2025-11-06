package day19;

import java.util.Scanner;

public class HandleExceptions {

	public static void main(String[] args) {

		System.out.println("Program is Started....");
		
        Scanner sc = new Scanner(System.in);
		
		//Example: - 1
		/*
		System.out.println("Enter a Number: - ");
		
		int num = sc.nextInt();
		
		try
		{
			System.out.println("Your OutPut:- "+100/num);	//Arithmetic Exception
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("Invalid Input");
			System.out.println(e.getMessage());  //use to fetch the reason for error
		}
		*/
        
        
        //Example: - 2 
        
        int a[]= new int[5];
		
		System.out.println("Enter your position(0-4): - ");
		int pos = sc.nextInt();
		
		System.out.println("Enter your Value: - ");
		int value = sc.nextInt();
		
		try
		{
		a[pos] = value;  //ArrayIndexOutofBoundException
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Invalid Position...");
			System.out.println(e.getMessage());
		}
		
        
		System.out.println("");
		  
		
        System.out.println("Program is Completed....");
		
	}

}
