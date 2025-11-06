package ObjectCalling;

public class B2 {

	public static void main(String[] args) {

		
		B1 obj = new B1();
		
		String var = obj.m2();
		
		System.out.println(var); //method-1
		
		System.out.println(obj.m2()); //Method-2
		
	}

}
