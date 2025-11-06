package Array_Assignments;

public class FindMinimumElement {

	public static void main(String[] args) {

		int a[]= {2, -3, 5, 8, 1, 0, -4};
		
		int min= a[0];
		
		for(int i=1;i<a.length;i++)
		{
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		
		System.out.println("Minimum value in the array: "+ min);	
		
		
	}

}
