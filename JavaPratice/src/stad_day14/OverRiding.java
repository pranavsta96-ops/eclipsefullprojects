package stad_day14;


class Grandparents
{
	void A()
	{
		System.out.println("Grand Parents");
	}
}

class Parents extends Grandparents 
{
	void A()
	{
		super.A();
		System.out.println("Parents");
	}
}

class Child extends Parents
{
	void A()
	{
		super.A();
		System.out.println("Child");
	}
}

public class OverRiding {

	public static void main(String[] args) {
		
		Child obj = new Child();
		obj.A();

	}

}
