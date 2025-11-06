package day7_assignment;

public class largest_lowestnumberinarray {

	public static void main(String[] args) {

		int a[]= {10,20,30,40,50};
		
		int max =a[0];
		
		for(int i=1;i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
		}
		
		System.out.println("Maximum Number in Array: "+ max);
		
		int min=a[0];
		
		for(int j=1;j<a.length;j++)
		{
			if(a[j]<min)
			{
				min=a[j];
			
			}
		}
		
		System.out.println("Minimum Value in Array: "+ min);
		
		
		
		
		
		
		
		
	}

}
