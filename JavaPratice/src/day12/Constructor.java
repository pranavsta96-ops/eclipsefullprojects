package day12;

//Constructor Overloading

public class Constructor {
	
	double length, width, height;
	
	Constructor ()  //Constructor- 1
	{
		length=width=height=0;
	}
	
	Constructor(double l, double w, double h) //Constructor-2
	{
		 length=l;
		 width=w;
		height=h;
	}
	
	Constructor(double area)
	{
		length=width=height=area;
	}
	
	double volume()
	{
		return(length*width*height); 
	}
	

}
