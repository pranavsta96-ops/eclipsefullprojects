package day19;

public class MultipleCatchBlock {

	public static void main(String[] args) {


	   
		String s = null;
		
		try
		{
			System.out.println(s.length());

		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
		
		/*
		catch(ArithmeticException e)
		{
			System.out.println("Handled Arithmetic Exception...");
		}
		
		catch(NullPointerException e)
		{
			System.out.println("Handled NullPointer Exception");
		}
		
		catch(NumberFormatException e)
		{
			System.out.println("Handled Number Fromat Exception");
		}
		*/
	}

}
