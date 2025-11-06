package ForLoopPractice;

import java.util.Scanner;

public class ReverseTheNumberUsingScannerClass {

	public static void main(String[] args) {
		
		System.out.println("Enter the Number");

		Scanner sc= new Scanner(System.in);
		
		 int num= sc.nextInt(); //int rev=0;
		/*/ * 
		 * while(num!=0) { rev=rev*10 +num%10; num=num/10; }
		 */
		
		/*
		 * StringBuffer sb= new StringBuffer(String.valueOf(num)); StringBuffer rev=
		 * sb.reverse(); System.out.println("Reverse Number is: "+rev);
		 */
		 
		 StringBuilder sbl= new StringBuilder();
		 sbl.append(num);
		 StringBuilder rev= sbl.reverse();
		 
		 System.out.println("Reverse Number is: "+rev);
		 
		 
	
				
	}

}
