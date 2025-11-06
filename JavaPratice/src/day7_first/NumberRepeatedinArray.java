package day7_first;

import java.util.Scanner;

public class NumberRepeatedinArray {

	public static void main(String[] args) {

		int a[]= {10,20,10,30,40,50,10,20,60};
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the value");
		int num= sc.nextInt();
		int count=0;
		
		for(int value:a)
		{
			if(value==num)
			{
				count++;
			}
		}
		
		System.out.println("Number of times repeated  "+ count);
		
		
		
		
		
		
		
		
	}

}
