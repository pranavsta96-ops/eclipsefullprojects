package day9_assignment;

import java.util.Scanner;

public class Count_WordsinString {

	public static void main(String[] args) {

		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter your String");
		
		String s= sc.nextLine();
		
		String words[]= s.trim().split("\\s+");  //\\s use to replace the white spaces
		
		System.out.println("Word Count: "+words.length);
		
		
	}

}
