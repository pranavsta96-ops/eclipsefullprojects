package stad_day5;

public class nonstatic {
	
	int a= 10;

	public static void main(String[] args) {
		
        nonstatic obj = new nonstatic();
        obj.A();
    }

    void A() {
        System.out.println("Value of a is: " + a);
    }
}

