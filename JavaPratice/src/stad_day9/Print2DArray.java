package stad_day9;

public class Print2DArray {

	public static void main(String[] args) {

		String a[][]= {{"Samsung", "Nokia"}, {"Vivo", "Apple"}};
		
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
				
				System.out.println(a[i][j]);
		}
	}

}
