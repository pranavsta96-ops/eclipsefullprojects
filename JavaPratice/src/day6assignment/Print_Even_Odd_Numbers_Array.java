package day6assignment;

public class Print_Even_Odd_Numbers_Array {

	public static void main(String[] args) {
		
		
		        int a[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

		        System.out.println("Print Even Numbers:");
		        for (int i = 0; i < a.length; i++) {
		            if (a[i] % 2 == 0) {
		                System.out.println(a[i]);
		            }
		        }

		        System.out.println("Print Odd Numbers:");
		        for (int i = 0; i < a.length; i++) {
		            if (a[i] % 2 != 0) {
		                System.out.println(a[i]);
		            }
		        }
		    }
		
		
}
