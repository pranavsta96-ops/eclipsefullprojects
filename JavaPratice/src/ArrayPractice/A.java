package ArrayPractice;

import java.util.Scanner;

public class A {

	public static void main(String[] args) {

		int a[]= new int[3];
		
		System.out.println("Enter your 3 number:");
		
		Scanner sc= new Scanner(System.in);
		
		int x= sc.nextInt();
		
		int sum=0;
		
		for(int i=0;i<a.length-1;i++)
		{
			sum=i++;
			System.out.println("Your addition of array are"+ sum);
		}
		
	
	}

}
