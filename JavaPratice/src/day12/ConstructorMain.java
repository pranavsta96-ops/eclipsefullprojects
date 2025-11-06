package day12;

public class ConstructorMain {

	public static void main(String[] args) {

		//Constructor con= new Constructor();  //1
		
		//Constructor con = new Constructor(10.00,15.00,20.00);  //2
		
		Constructor con = new Constructor(30.00);  //3
		System.out.println(con.volume());
	}

}
