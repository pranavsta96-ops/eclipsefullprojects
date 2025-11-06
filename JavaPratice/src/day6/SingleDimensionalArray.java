package day6;

import java.util.Arrays;

//(1) Declare an array 
//(2) Add Values into array
//(3) Find size of an array 
//(4) Read single value from an array 
//(5) Read multiples values from an array 

public class SingleDimensionalArray {

	public static void main(String[] args) {

		//(1) Declaring array 
		
		//Approach1:- 
		
		/*int a[]= new int[5]; //Declaration 
		
		//Adding values into array 
		a[0]=10;
		a[1]=20;
		a[2]=30;
		a[3]=40;
		a[4]=50; */
		
		//Approach-2(Declaration + Addition values into array 
		
		int a[]= {10,20,30,40,50};
		
		//Find size of array 
		
		System.out.println(a.length);
		
		//Read single value from an array 
		System.out.println(a[0]);
		
		//Read multiple value from an array
		
		//Method-1
	  
		System.out.println(Arrays.toString(a));
		//Method-2
		
		//normal for loop 
		
		/*for(int i=0;i<=4;i++) *///use this if we know the size of array
			/*for(int i=0;i<a.length;i++) //use this if we don't know the size of array 
		{
			System.out.println(a[i]); 
		} */
		
		//Enchanced For loop  /for...each loop 
		
		for(int Value:a)
		{
			System.out.println(Value);
		}
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
