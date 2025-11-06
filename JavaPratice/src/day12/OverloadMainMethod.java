package day12;

//Overloading main method concept

public class OverloadMainMethod {
	
	void main(int a)  //method-1
	{
		System.out.println(a);
	}
	
	void main(int a, int b)
	{
		System.out.println("Sum: "+ (a+b));
	}

	
	
	public static void main(String[] args) {

		OverloadMainMethod obj = new OverloadMainMethod();
		obj.main(100);
		obj.main(100, 200);
		
	}

}
