package day11;

public class Greetings {
	
	
	//Create through No Parameter and No Return Value

	
	void m1()
	{
		System.out.println("Hello");
	}

	//No parameter but return value
	
	String m2()
	{
		return("Hello, how are you");
	}
	
	//Takes Parameter but no return value
	
	void m3(String name)
	{
		System.out.println(name);
	}
	
	//Takes parameter and return value 
	
	String m4(String name)
	{
		return("Hello "+name);
	}
}
