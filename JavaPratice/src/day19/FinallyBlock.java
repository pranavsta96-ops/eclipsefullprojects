package day19;

public class FinallyBlock {

	public static void main(String[] args) {

		String s = null;
		
		try
		{
			System.out.println(s.length());
		}
		catch(ArithmeticException e)
		{
			System.out.println("Exception Handled");
		}
		
		finally
		{
			System.out.println("Entered into Finally Block");
		}
	}

}
