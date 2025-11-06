package day7_Second;

import java.util.Arrays;

public class ShortingElementInArray {

	public static void main(String[] args) {

		int a[]= {100,300,200,50,400};
		System.out.println("Before Shorting the Array:"+ Arrays.toString(a));
		
		Arrays.sort(a);
		
		System.out.println("After sorting the array:" + Arrays.toString(a));
	}

}
