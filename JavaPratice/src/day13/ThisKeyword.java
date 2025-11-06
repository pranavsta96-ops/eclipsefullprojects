package day13;

public class ThisKeyword {
	
	int x,y;     //class variables or instance variables
	
	void setData(int x, int y)
	{
		this.x=x;
		this.y=y;
		
	}
	
	void display()
	{
		System.out.println(x+ "   "+ y);
	}

	public static void main(String[] args) {
		
		ThisKeyword obj = new ThisKeyword();
		obj.setData(10, 20);
		obj.display();

	}

}
