package Array_Assignments;

public class PrintOddIndices {

	public static void main(String[] args) {

		String a[]= {"ab", "bc", "cd", "de", "ef", "fg", "gh"};
		
		for(int i=0;i<a.length;i++)
		{
			if(i%2!=0)
			{
				System.out.println("Index " + i + ": " + a[i]);

			}
		}
	}

}
