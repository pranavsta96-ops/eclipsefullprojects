package ForLoopPractice;

import java.util.Scanner;

public class MultiplicationthroughScanner {

	public static void main(String[] args) {
		
		System.out.println("Enter the value");

		Scanner sc= new Scanner(System.in);
		
		int table =sc.nextInt();
	
	  for(int i=1;i<=10;i++)
		{
			System.out.println(table+"X"+i+"="+table*i);
		}
	}

}
