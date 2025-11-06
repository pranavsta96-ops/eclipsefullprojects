package day7_first;

import java.util.Scanner;


public class SearchingElementsinArray {

	public static void main(String[] args) {

		int a[]= {10,20,30,40,50};
		
		Scanner sc= new Scanner(System.in);
		
		System.out.println("Enter the value");
		int search_num=sc.nextInt(); // use to enter the value in console for search_num
		
		
		boolean Status =false;  //use to print if the value is not found 
		
		for(int i=0; i<=a.length-1;i++)
		{
			if(search_num==a[i])
			{
				System.out.println("Element Found");
				Status=true;    //use to make the status true when found the value 
				break; // use to jump the statement whenever it found the value
			}
		}
		if(Status==false)  //if none of the value match so the loop will come here 
		{
			System.out.println("Element not found");
		}
		
		
		
	}

}
