package day12;

//Call by Variable--- another class reference("CallbyValue")

public class Test {
	
	int number; //this value not use anywhere
	
	void m1(int number)
	{
		number=number+10;
		System.out.println("Value in the method " + number);
	}
	
	

}
