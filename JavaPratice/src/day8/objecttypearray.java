package day8;

import java.util.Arrays;

public class objecttypearray {

	public static void main(String[] args) {

		Object a[]= new Object[5];
		
		a[0]= 100;
		a[1]= 10.22;
		a[2]= 'A';
		a[3]= true;
		a[4]= "Pranav";
		
		System.out.println(Arrays.toString(a));
	
	}

}
