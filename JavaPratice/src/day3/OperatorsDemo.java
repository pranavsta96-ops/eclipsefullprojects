package day3;

public class OperatorsDemo {

	public static void main(String[] args) {
	
		//Arithmetic Operators- +,-,*,/,%
		
		int a =20, b =10;
		
		System.out.println("Sum of a and b is:"+ (a+b));
		System.out.println("Difference of a and b is:"+ (a-b));
		System.out.println("Multiplication of a and b is:"+ (a*b));
		System.out.println("Division of a and b is:"+ (a/b));
		System.out.println("Moduler of a and b is:"+ (a%b));
		
		//Relational/comparison operators- >, >=,<, <=, !=, ==
		//returns boolean value 
		
		System.out.println(a>b);
		System.out.println(a>=b);
		System.out.println(a<b);
		System.out.println(a<=b);
		System.out.println(a!=b);
		System.out.println(a==b);
		
		//logical operators && , ||, !
		//Return boolean value- true or false
		//Work between 2 boolean value
		
		boolean x = true;
		boolean y = false; 
		
		System.out.println(x && y ); //print false
		System.out.println(x || y);  // print true
		System.out.println(!x);      // print false
		System.out.println(!y);      //print true
		
		//Exercise 
		boolean b1 = 10>20;
		System.out.println(b1); //False
		
		boolean b2 = 20>10;
		System.out.println(b2); //true
		
		System.out.println(b1 && b2); //false
		
		System.out.println(b1 || b2); //true
		
		System.out.println(!b1);  //true
		
		System.out.println(!b2);  //false
		
		System.out.println((10<20) && (20>10)); //true
		
		System.out.println((10<20) || (20>10)); //true
		
	System.out.println(!(10<20));  //false
	
	
        
		

		

		

	}

}
