package stad_day16;

abstract class Shape
{
	abstract void Draw();
	
	
}

class Child extends Shape //inheritence concept 
{
	void Draw()
	{
		System.out.println("Abstract Concept");
	}
}



public class AbtractClass {

	public static void main(String[] args) {
		
		Child obj = new Child();
		obj.Draw();

		
	}

}
