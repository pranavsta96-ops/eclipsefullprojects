package stad_day14;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class PolyJava {
	
	void A()
	{
		System.out.println("First Method");
	}
	
	void A(int a)
	{
		System.out.println(a);
	}

	void A(int a, int b)
	{
		System.out.println(a+b);
	}
	
	void A(String name, int age)
	{
		System.out.println("My Name is:- "+name+ " ,age:- "+age);
	}
	
	
	public static void main(String[] args) {
		
		PolyJava obj = new PolyJava();
		
		obj.A();
		obj.A(10);
		obj.A(10, 20);
		obj.A("Pranav", 28);
		

	}

}
