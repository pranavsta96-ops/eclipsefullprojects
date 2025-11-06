package day16;

interface Shape 

{
	int length = 10;   //final and static(by default)
	int width = 20;    // final and static(by default)
	
	void Circle();  //abstract method
	
	default void Square()  //default method
	{
		System.out.println("This is square- default method");
	}
	
	static void Rectangle()  //static method 
	{
		System.out.println("This is rectangle- static method");
	}
	
	
}

public class InterfaceDemo implements Shape {
	
	//Implement abstract class in main method 
	
	public void Circle()
	{
		System.out.println("This is abstract method- Circle");
	}
	
	void Triangle()
	{
		System.out.println("This is a triangle");
	}
	

	public static void main(String[] args) {

		//Scenario-1
		
		/*
		 * InterfaceDemo obj = new InterfaceDemo(); obj.Circle(); //abstract calling
		 * obj.Square(); //default calling
		 * 
		 * Shape.Rectangle(); //static calling
		 * 
		 * System.out.println(Shape.length+Shape.width); //direct calling because in
		 * interface it is bydefault static System.out.println(obj.length+obj.width);
		 * //through object calling
		 */
		
		
		//Scenario -2 
		
		Shape sh = new InterfaceDemo();  //creating object through Interface
		sh.Circle();
		sh.Square();
		//sh.Rectangle();   //Cannot access due to this the static method belongs to InterfaceDemo Class
		Shape.Rectangle();
		
		//sh.Triangle();  //Cannot access because triangle is created in the class not interface
		
		
		
	}

}
