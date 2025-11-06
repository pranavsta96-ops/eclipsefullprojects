package day13;

public class StaticDemo {
	
	static int a= 10;  //static variable  
	int b= 20;    //non-static variable 

	
	static void m1()
	{
		System.out.println("m1 is a static variable");
		
	}
	
	void m2()
	{
		System.out.println("m2 is non static variable");
	}
	
	void m3()
	{
		System.out.println(a);
		System.out.println(b);
		m1();
		m2();
		
	}
	
	
	public static void main(String[] args) {

		//We can access static variable directly without defining an object
		
		//System.out.println(a);
		//m1();
		
	
		StaticDemo sd= new StaticDemo();
		
		//System.out.println(sd.b);
		//sd.m2();
		sd.m3();
		
	}

}
