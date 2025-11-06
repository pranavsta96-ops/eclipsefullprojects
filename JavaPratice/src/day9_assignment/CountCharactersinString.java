package day9_assignment;

import java.util.Scanner;

public class CountCharactersinString {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your String");
		
		String s= sc.nextLine();
		
		int count= 0;
		
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i) != ' ')
			{
				count++;
			}
		}
		
		System.out.println("Character Count: "+ count);
		
	}

}
