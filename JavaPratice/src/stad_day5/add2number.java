package stad_day5;

public class add2number {
	
	int a= 10;
	int b=20;
	int c=0;
	int d=0;
	int e=0;
	
	
	

	public static void main(String[] args) {
		
		add2number  obj = new add2number();
		
		obj.Add();
		obj.Sub();
		obj.mul();
		
		
		

	}

	void Add()
	{
		 c= a+b;
		System.out.println("c=" +c);
	}
	
	void Sub()
	{
		d=a-b;
		System.out.println("d= "+d);
	}
	
	void mul()
	{
		e=a*b;
		System.out.println("e="+e);
	}
	
	
	
}
