package day15;

//Final Variable

class Test
{
	final int x= 100;
}

public class FinalKeyword {

	public static void main(String[] args) {
		
		Test t= new Test();
		
		//t.x=200;  //we cannot change the value of x, becasue x is the final keyword
		System.out.println(t.x);

	}

}
