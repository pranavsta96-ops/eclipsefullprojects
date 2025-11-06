package day7_first;

import java.util.Scanner;

public class CountOfEvenandOddNumbers {

	public static void main(String[] args) {

int a[]= {1,2,3,4,5,6,7,8,9,10};

        int even=0;
        int odd=0;
        
    for(int value:a)
    {
    	if(value%2==0)
    	{
    		even++;
    	}
    	
    	else
    	{
    		odd++;
    	}
    	
    }
    
    System.out.println("Number of Even Number: "+even);
    System.out.println("Number of Odd Numbers: "+odd);
		
		
		
	}

}
