package day15;

class Bank
{
	double roi()
	{
		return 0;
	}
}

class ICICI extends Bank
{
	double roi()
	{
		return 10.5;
	}
}

class HDFC extends Bank
{
	double roi()
	{
		return 9.5;
	}
}

class SBI extends Bank
{
	double roi()
	{
		return 11.5;
	}
}

public class OverridingDemo {

	public static void main(String[] args) {
		
		SBI obj = new SBI();
		double rate = obj.roi();
		System.out.println(rate);
		

	}

}
