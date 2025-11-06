package day18;

class Animal{}

class Dog extends Animal{}

class Cat extends Animal{}

public class TypeCasting2 {

	public static void main(String[] args) {
		
		//Rule 1: - Conversion is valid or not 
		//The type of 'D' and 'C' must have the relation of parent- child or vice-versa
		
		/*
		Animal an = new Dog();
		
		//A  //B   //C  //D
		Cat  ct = (Cat) an;  //valid as per Rule 1
		*/
		
		/*
		Dog dg = new Dog();
		Cat ct = (Cat) dg   //not valid as per Rule 1
		*/
		
		//Rule 2: - Assignment is valid or not 
		// 'C' must be either same or child of 'A'
		
		/*
		Animal an = new Dog();
		
		//A  //B   //C   //D
		Cat   ct = (Cat)  an;  //valid as per Rule 2
		Animal ct1 = (Cat) an; //valid as per Rule 2
		*/
		
		/*
		Animal an = new Dog();
		
		Cat ct = (Dog) an; //not valid as per Rule 2
		*/
		
		//Rule 3: - The underlying object type of 'D' must be either same or child of 'C'
		
		Animal an = new Dog();
		
		//A  //B  //C    //D
		Cat   ct = (Cat)   an; //not valid as per Rule 3
		
		Dog dg = (Dog) an; //valid as per Rule 3 
		
		
		
		
		
		
		
		
		                     
		
		

		
	}

}
