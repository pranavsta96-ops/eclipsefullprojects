package stad_day16;

import java.util.Scanner;

public class Exeptionhandling {

	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter first number: ");
            int a = sc.nextInt();
            //String Name =sc.n

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            int result = a * b;
            System.out.println("Multiplication result: " + result);
        } catch (Exception e) {
            System.out.println(e);
        } 
            sc.close();
        }
    }



	


