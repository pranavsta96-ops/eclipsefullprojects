package day14;

class Parent
{
	void display(int a)
	{
		System.out.println(a);
	}
}



class Child1 extends Parent
{
	void show(int b)
	{
		System.out.println(b);
	}

		
}


class Child2 extends Parent
{
	void print(int c)
	{
		System.out.println(c);
	}
}

public class HierarchyInheritence {

	public static void main(String[] args) {

		Child1 obj = new Child1();
		obj.display(10);
	    obj.show(20);
	    
	    Child2 obj2 = new Child2();
	    
	    obj2.display(10);
	    obj2.display(20);
		
	}

}
