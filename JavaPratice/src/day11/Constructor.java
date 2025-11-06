package day11;

public class Constructor {

	int x, y;
	
	Constructor()  //default constructor- where no parameter is passed
	{
		x=10;
		y=20;
	}
	
	Constructor(int a, int b) //Parameterized constructor- where parameters are passed
	{
		x=a;
		y=b;
		
	}
	
	void sum()
	{
		System.out.println("Addition of a & b is: "+ (x+y));
	}
	
	public static void main(String[] args) {
		
		/*Constructor con = new Constructor();
		con.sum(); */ //print using default constructor
		
		Constructor con = new Constructor(50,25);
		
		con.sum();  //print using parameterized constructor
				
		
		
		
		

	}

}
