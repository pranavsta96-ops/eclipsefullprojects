package JavaForLoopAssignment;

public class PrintSumOfNaturalNumbers {

	public static void main(String[] args) {
		
		//Print Sum of Natural Numbers from 1 to 100
		
		int sum=0;
		
		for(int i=1;i<=100;i++)
		{
			sum=sum+i;
		}
		System.out.println("Sum: "+sum);
	}

}
