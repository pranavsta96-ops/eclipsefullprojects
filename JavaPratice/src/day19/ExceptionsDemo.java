package day19;

import java.util.Scanner;

public class ExceptionsDemo {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		//Example: - 1
		
		/*
		System.out.println("Enter a Number: - ");
		
		int num = sc.nextInt();
		
		System.out.println("Your OutPut:- "+100/num);  //Arithmetic Exception
		*/
		
		
		//Example2
		
		/*
		int a[]= new int[5];
		
		System.out.println("Enter your position(0-4): - ");
		int pos = sc.nextInt();
		
		System.out.println("Enter your Value: - ");
		int value = sc.nextInt();
		
		a[pos] = value;  //ArrayIndexOutofBoundException
		
		System.out.println(a[pos]);
		*/
		
		/*
		String s = "Welcome";
		int num = Integer.parseInt(s);  //NumberFromatException
		System.out.println(num);
		*/
		
		String s = null;
		System.out.println(s.length());  //Null Pointer Exception 
		
		
		
		
		
		
	}

}
