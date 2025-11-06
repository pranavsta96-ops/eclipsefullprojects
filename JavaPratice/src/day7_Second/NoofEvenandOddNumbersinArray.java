package day7_Second;

public class NoofEvenandOddNumbersinArray {

	public static void main(String[] args) {

		int a[]= {10,11,12,13,14,15,16,17,18,19,20};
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
		
		System.out.println("No of Even Numbers:"+ even);
		
		System.out.println("No of Odd Numnbers:"+ odd);
		
		
		
		
		
		
		
		
		
	}
	

}
