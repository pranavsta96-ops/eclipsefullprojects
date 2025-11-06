package day6;

import javax.swing.plaf.synth.SynthOptionPaneUI;

/*(1) Declare an array 
(2) Add value into array
(3) Find size of an array 
(4) Read single value from array 
(5) Read multiple values from array */


public class Twodimensionalarray {

	public static void main(String[] args) {
		
		//Approach-1
		//Declaration 
		/*int a[][]= new int [3][2];
		
		//Assign Values 
		a[0][0]=100;
		a[0][1]=200;
		
		a[1][0]=300;
		a[1][1]=400;
		
		a[2][0]=500;
		a[2][1]=600; */
		
		//Approach-2:- Declaration + adding values 
		
		int a[][]= { 
				{100,200}, 
				{300,400},
				{500,600}
		};
		
		//Find size of an array 
		
		/*System.out.println(a.length); //Print no of rows
		
		System.out.println(a[0].length); //Print length of coloum 
		
		System.out.println(a[1][1]); //Print 400 from table */
		
		//Reading data from 2d array 
		
	/*	for(int i=0; i<=2;i++)             

		{
			for(int j=0; j<=1;j++)            //Use of define of we know the no of row and column 
			{
				System.out.println(a[i][j]);
			}
		} */
		
	/*	for(int i=0; i<=a.length-1;i++)
		{
			for(int j=0; j<=a[i].length-1;j++)
			{                                    //this method used when we don't know the row and column 
				System.out.print(a[i][j]+"  ");
			}
			System.out.println();
		} */
		
		//Enhanced for loop
		
		for(int arr[]:a)
		{
			for(int Value:arr)
			{
				System.out.println(Value);
			}
		} 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
