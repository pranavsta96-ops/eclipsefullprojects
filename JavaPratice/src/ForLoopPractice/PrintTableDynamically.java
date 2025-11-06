package ForLoopPractice;

public class PrintTableDynamically {
	
	void table()
	{
		for(int i=1;i<=10;i++)
		{
			System.out.println("5X"+i+"="+5*i);
		}
	}



	public static void main(String[] args) {

		PrintTableDynamically obj = new PrintTableDynamically();
		
		obj.table();
		
	}

}
