package day7_Second;

public class HowmanytimeNumberRepeatedinArray {

	public static void main(String[] args) {

		int a[]= {10,20,30,40,50,40,30,40,70,80};
		
		int num=40;
		int count=0;
		for(int value:a)
		{
			if(value==num)
			{
			   count++;	
			}
		}
		
		System.out.println("number of times repeated:"+ count);
		
		
		
		
		
		
	}


}
