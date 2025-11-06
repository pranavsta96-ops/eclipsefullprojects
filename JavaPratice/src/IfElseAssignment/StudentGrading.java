package IfElseAssignment;

import java.util.Scanner;

public class StudentGrading {

	public static void main(String[] args) {
		
		System.out.println("Enter the Score of Candidate");

		Scanner sc= new Scanner(System.in);
		int Score = sc.nextInt();
		
		if(Score>=90)
		{
			System.out.println("Grade : A");
		}
		
		else if(Score>=75)
		{
			System.out.println("Grade : B");
		}
		
		else if(Score>=60)
		{
			System.out.println("Grade : C");
		}
		
		else if(Score>=50)
		{
			System.out.println("Grade : D");
		}
		
		
		else
		{
			System.out.println("Grade : F");
		}
		
		
		
	}

}
