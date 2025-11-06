package day7_assignment;

import java.util.Arrays;

public class sortingelements_forloop {

	public static void main(String[] args) {

		
		// Bubble sort Method 
		
		int a[]= {50,40,30,10,100};
		
		//Iteration1 for understanding only 
		
		/*
		 *  1 loop- 40,30,10,50, 100 -- 100
		 *  2 loop- 30,10,40,50,100 -- 50,100 
		 *  3 loop-10,30,40, 50,100 -- 40,50,100 
		 *  4 loop- 10,30,40,50,100 -- 30,40,50,100
		 */
		
	System.out.println("Before sorting"+ Arrays.toString(a));
	
	int n= a.length;  //this will give length of the array 
	
	for(int i=0; i<n-1;i++)  //Number of passes
	{
		for(int j=0;j<n-i-1;j++)  //Iteration in each pass 
		{
			if(a[j]>a[j+1])
			{
				int temp= a[j];  //stores 50
				 a[j]= a[j+1];  //40
				 a[j+1]= temp;  //50
				
			}
						
		}
	}
	
	System.out.println("After sorting"+ Arrays.toString(a));			
	
	
	
		
		
	}

}
