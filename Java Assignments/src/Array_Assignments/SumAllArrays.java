package Array_Assignments;

import java.util.Arrays;

public class SumAllArrays {

	public static void main(String[] args) {

		int [] a= {1,2,3,4,5};
		
		int sum=0;
		
		System.out.println(Arrays.toString(a));
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
			
			
		}
		
		System.out.println(sum);
		
		
	}

}
