package day7_Second;

import java.util.Scanner;

public class SearchingElementsInArray {

	public static void main(String[] args) {

		int a[]= {10,20,30,40,50,60,40,30,10,80};
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Search the Number:" );
		
		int search_num= sc.nextInt();
		
		boolean status= false;
		
		for(int i=0;i<=a.length-1;i++)
		{
			if(search_num==a[i])
			{
				System.out.println("Element Found");
				status=true;
				break;
			}
		}
		
		if(status==false)
		{
			System.out.println("Element not found");
		}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
