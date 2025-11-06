package day19;

import java.util.Scanner;

public class ThrowKeyword {
	
	void checksum(int num )
	{
		if(num<1)
		{
			throw new ArithmeticException("Number is Negative, Cannot Calculate Square");
		}
		
		else
		{
			System.out.println(num*num);
		}
	}

	public static void main(String[] args) {
		
		System.out.println("Enter your input: - ");
		
		Scanner sc = new Scanner(System.in);
		
		int input = sc.nextInt();

		ThrowKeyword tk = new ThrowKeyword();
		try
		{
		tk.checksum(input);
		}
		catch(ArithmeticException e)
		{
			System.out.println("Data is not valid..");
			System.out.println(e.getMessage());
		}
		sc.close();
	}
	

}
