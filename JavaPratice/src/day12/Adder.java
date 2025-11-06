package day12;

//polymorphism--- method overloading concept

public class Adder {

int a= 10, b=20;

void sum()   //method-1
{
	System.out.println(a+b);
}

void sum(int x, int y)   //method-2
{
 
	System.out.println(x+y);
}

void sum(int x, double y)   //method-3
{
	System.out.println(x+y);
}


void sum(double x, double y)  //method-4
{
	System.out.println(x+y);
}


void sum (double y, int x)   //method-5
{
	System.out.println(x+y);
}








}
