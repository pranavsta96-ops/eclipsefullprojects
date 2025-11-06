package day18;

class Parent 
{
	String name = "Pranav";
	
	void m1()
	{
		System.out.println("This is m1 from Parent Class");
	}

}

class Child extends Parent
{
	int id = 101;
	
	void m2()
	{
		System.out.println("This is m2 from Child Class");
		
	}
}



public class TypeCastingObjects1 {

	public static void main(String[] args) {

		/*
		Child ch = new Child();
		
		System.out.println(ch.name);
		ch.m1();
		
		System.out.println(ch.id);
		ch.m2();
		*/
		
		//Below in the example of upcasting in class 
		/*
		Parent p = new Child();
		System.out.println(p.name);
		p.m1();   //when we create reference variables from parent class, we can only access parents
		*/
		
		
		//Below is the example of downcasting in class 
		
		Parent p = new Parent();
		Child ch = (Child) p;
		
		System.out.println(ch.name);
		System.out.println(ch.id);
		ch.m1();
		ch.m2();
		
		//Above code is not possible (so ignore it )
		
		
		
		
		
		
		
		
		
	}

}
