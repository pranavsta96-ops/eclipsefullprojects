package day12;


//Passing copy of the variable
public class CallbyValue {

	public static void main(String[] args) {

		Test t= new Test();
		int number =100;
		System.out.println("Before method "+number);
		t.m1(number);
		
		System.out.println("After method "+ number); //here original value not get change 
		
		
	}

}
