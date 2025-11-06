package day16;

public class Child_MultipleInheritence implements I1_MultipleInheritence,I2_MultipleInheritence
{
	
	public void m1()
	{
		System.out.println("This is m1");
	}
	
	public void m2()
	{
		System.out.println("This is m2");
	}

	public static void main(String[] args) {
		
		Child_MultipleInheritence mi= new Child_MultipleInheritence();
		mi.m1();
		mi.m2();
		System.out.println(mi.x);
		System.out.println(mi.y);
		System.out.println(mi.x+ mi.y);
		
		

		
	}

}
