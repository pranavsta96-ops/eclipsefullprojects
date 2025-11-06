package day7_assignment;

public class find_missing_number_inarray {

	public static void main(String[] args) {

		int a[]= {1,4,5,3};
		int sum1=0;
		int sum2=0;
		
		for(int i=0;i<a.length;i++)
		{
			sum1=sum1+a[i];
		}
		
		System.out.println("Sum of Elements in Array: " +sum1);
		
		for(int j=1;j<=5;j++)
		{
			sum2= sum2+j;
		}
		
		System.out.println("Sum of Range in Array: "+ sum2);
		
		System.out.println("Missing Number in Array: "+ (sum2-sum1));
		
		
		
		
		
		
		
	}

}
