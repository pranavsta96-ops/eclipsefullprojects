package stad_day12;

public class Constructor {
	
	Constructor()
	{
		int a=10, b=20;
		System.out.println(a>b);
	}
	
	Constructor(int a)
	{
		System.out.println(a);
	}


	public static void main(String[] args) {

		Constructor obj= new Constructor();
		Constructor ob1= new 	Constructor(10);


	}

}
