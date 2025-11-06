package ObjectCalling;

public class D2 {

	public static void main(String[] args) {

		D1 obj = new D1();
		
		String var2= obj.m4("Pranav");
		
		System.out.println(var2);//Method-1
		
		System.out.println(obj.m4("pranav")); //Method-2
		

		
		
	}

}
