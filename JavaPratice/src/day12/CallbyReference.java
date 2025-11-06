package day12;

//call by reference class

public class CallbyReference {

	public static void main(String[] args) {

		Test1 obj = new Test1();
		obj.number=100; //call number from Test1
		System.out.println("Value before method "+obj.number);
		obj.m2(obj);
		
		System.out.println("Value after method "+ obj.number); //here original value get change
				
	}

}
