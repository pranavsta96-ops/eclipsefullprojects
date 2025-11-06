package day14;

//Multilevel Inheritance


	
	class A
	{
		int a;
		void display()
		{
			System.out.println(a);
		}
	}
	
	class B extends A
	{
		int b;
		void show()
		{
		   System.out.println(b);	
		}
	}
	
	class C extends B
	{
		int c;
		void open()
		{
			System.out.println(c);
		}
		
	}

	
	public class InheritenceType {
	public static void main(String[] args) {
		
		C obj = new C();
		obj.a=10;
		obj.b=20;
		obj.c=30;
		obj.display();
		obj.show();
		obj.open();
		
		System.out.println((obj.a + obj.b+ obj.c));
		

		
	}

}
