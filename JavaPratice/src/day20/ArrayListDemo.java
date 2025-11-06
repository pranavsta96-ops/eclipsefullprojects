package day20;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) {


		//Declaration 
		//Below method use to store heterogeneous type of data
		
		ArrayList mylist = new ArrayList();
		//List mylist = new ArrayList();
		
		
		//Below method is use to store homogeneous type of data
		//ArrayList<Integer>mylist = new ArrayList<Integer>();
		
		//Adding data into arraylist 
		
		mylist.add(100);
		mylist.add("Welcome");
		mylist.add(100.50);
		mylist.add(true);
		mylist.add('A');
    	mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		//Size of arraylist 
		System.out.println("Size of Array List is: - " +mylist.size()) ;
		
		//Printing Arraylist 
		
		System.out.println(mylist);
		
		//Remove Element from Arraylist 
		
		mylist.remove(5);
		System.out.println(mylist); 
		
		//Insert Element in Middle of the list 
		
		mylist.add(2, "Pranav");
		
		System.out.println(mylist);
		
		//Modify element in arraylist 
		
		mylist.set(2, "Singh");
		
		System.out.println("Print modified data:- "+ mylist);
		
		//Access Specific Element from Arraylist
		
		mylist.get(4);
		
		System.out.println("Index of 4 is : - "+mylist.get(4));
		
		
		//Reading all the elements from Arraylist
		
		//(1) by using normal for loop 
		
		/*
		for(int i = 0; i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		*/
		
		//(2) Reading data using for each loop(Enhanced for loop) 
		
		/*
		for(Object x:mylist)
		{
			System.out.println(x);
		}
		*/
		
		//(3) Using Iterator (special type of class, specially used in Collections) 
		
		/*
		Iterator it = mylist.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		} 
		*/
		
		//Checking arraylist is empty or not 
		
		//System.out.println("Is ArrayList is empty: - "+ mylist.isEmpty());
		
		//Remove random elements from the arraylist 
		
		//For this we need to create another list to perform this activity 
		
		ArrayList mylist2 = new ArrayList();
		mylist2.add(100);
		mylist2.add("Welcome");
		mylist2.add("Singh");
		
		mylist.removeAll(mylist2);
		System.out.println("After removing multiple elements: - "+ mylist);
		
		//Remove all the elements/clear 
		
		mylist.clear();
		
		System.out.println("Is arraylist is empty? "+ true);
		

		
		
		
		






		
		
		
	}

}
