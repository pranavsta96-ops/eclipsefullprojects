package day6assignment;

public class SumofNumbersInArray {

	public static void main(String[] args) {

		int a[]= {2,3,4,5,6};
		int sum=0;
		
		for(int i=0; i<=a.length-1;i++)
		{
			sum=sum+a[i];
					
		}
		System.out.println(sum);
	}

}
