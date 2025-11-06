package day20;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashsetDemo {

	public static void main(String[] args) {

		//Declaration 
		
		HashSet myset = new HashSet();
		
		//Set myset = new HashSet();
		
		//Homogeneous example 
		
		//HashSet<String> myset = new HashSet<String>();
		
		myset.add(100);
		myset.add("Pranav");
		myset.add(10.25);
		myset.add('P');
		myset.add(true);
		myset.add(null);
		myset.add(100);
		
		//Printing Hashset
		
		System.out.println("Initial Data:- "+myset);
		
		//Size of Hashset 
		
		System.out.println("Size of Hashset is : - "+ myset.size());
		
		//Removing Element
		
		myset.remove(10.25);
		
		System.out.println("After Removing the Data: - " + myset);
		
		//Inserting element - not possible 
		
		//Access Specific Element - /*not possible (but workaround is available by converting
		/*Hashset to ArrayList */
		
		ArrayList al = new ArrayList(myset);
		System.out.println(al);
		System.out.println(al.get(2)); 
		
		//Read all elements using each loop 
		
		/*
		for(Object x:myset)
		{
			System.out.println(x);
	
		}
		*/
		
		//Read all elements using Iterator 
		
		/*
		Iterator it = myset.iterator();
		
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		*/
		
		//Clearing all the elements in hashset
		
		myset.clear();
		
		System.out.println(myset);
		
		System.out.println(myset.isEmpty());
		
		
		
		
		
		
		





		
		
		
	}

}
