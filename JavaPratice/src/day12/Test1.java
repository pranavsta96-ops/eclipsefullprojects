package day12;

//Call by class ---- another class reference("CallbyReference")

//Here we call the class variable as the object in method

public class Test1 {
	int number;
	
	void m2(Test1 t) //creating object of variable for calling number
	{
		t.number=t.number+10;
		
		System.out.println("Value in the object "+ t.number);
	}

}
