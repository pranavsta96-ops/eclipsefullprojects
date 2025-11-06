package day17;

public class DataConversion {

	public static void main(String[] args) {

		//Scenerion1: -Convert String to( int, double,char,boolean etc..)
		
		//1. String to int 
		
		//String s = "Welcome"; // cannot convert to number, because it contains the characters
		
		/*String s1="10";
		String s2="20";
		int sum = Integer.parseInt(s1)+Integer.parseInt(s2);
		System.out.println(sum); */
		
		//2. String to double 
		
		/*String s1= "10.5";
		String s2= "15.5";
		
		double sum = Double.parseDouble(s1)+Double.parseDouble(s2);
		System.out.println(sum);
		
		//3.String to boolean 
		
		//String s = "Welcome"; //cannot convert, because boolean contains only true or false
		
		/*String s= "true";
		boolean b= Boolean.parseBoolean(s);
		System.out.println(b); */
		
		//4. String to Character (Is not possible)
		
		//String s= "Welcome"; //cannot convert, because charater contains only one character.
		
		/*String s= "A";
		Character.parse*/
		
		
		
		
		
		//Scenerio-2  --Convert(int,double,boolean,char etc) to String
		
		/*int i = 100; 
		double d = 100.5;
		boolean b = true;
		char c = 'A';
		
		String si=String.valueOf(i);
		String sd =String.valueOf(d);
		String sb= String.valueOf(b);
		String sc= String.valueOf(c);
		
		System.out.println(si);
		System.out.println(sd);
		System.out.println(sb);
		System.out.println(sc); */
		
		
		//Scenerio-3  
		//int to double
		
		int a = 10;
		
		double d1 =a;
		System.out.println(d1);
		
		//double to int 
		
		double d2 = 10.5;
		int b = (int) d2;
		System.out.println(b);
		
		
		
		
		
		
		
		
		
	}

}
