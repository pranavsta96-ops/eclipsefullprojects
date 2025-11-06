package day15;

public class Animal {
	
	String Color = "White";
	
	void eat()
	{
		System.out.println("Eating....");
	}
	
	Animal()  //Constructor
	{
		System.out.println("This is Animal");
	}
	
	Animal(String name)
	{
		System.out.println(name);
	}

}

class Dog extends Animal
{
	String Color = "Black";
	
	void Displaycolor()
	{
		System.out.println(super.Color );
	}
	
	void eat()
	{
		super.eat();
	}
	
	
	Dog()   //Constructor
	{
		//System.out.println("This is Dog");
	}
	
	Dog(String name)
	{
		super(name);
	}
}
