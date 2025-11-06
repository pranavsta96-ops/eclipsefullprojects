package day7_first;

public class PrintArraysinReverseOrder {

	public static void main(String[] args) {
		
		//Print via for loop

		int a[]= {10,20,30,40,50,60,70};
       
		/*for(int i=4; i>=0;i--)
		{
			System.out.println( i);
		} */
		
		//print via while loop
		
		int i =a.length-1;
		while(i>=0)
		{
			System.out.println(a[i]);
			i--;
		}
		
		
		
		
		
	}

}
