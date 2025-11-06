package day20;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapDemo {

	public static void main(String[] args) {

		//Declaration 
		
		/* HashMap hm = new HashMap();
		Map hm = new HashMap(); */
		
		
	 HashMap<Integer,String> hm = new HashMap<Integer,String>();
	 
	 //Adding Pairs
	 
	 hm.put(101,"Pranav");
	 hm.put(102,"Vinay");
	 hm.put(103,"Sagar");
	 hm.put(104,"Pranav");

	 //Print data
	 System.out.println(hm);

	 //Size of HashMap 
	 
	 System.out.println(hm.size());

	 //Remove Pair 
	 
	 hm.remove(103);
	 System.out.println(hm);
	 
	 //Access value of the Key 
	 
	System.out.println(hm.get(101));
	
	//get all the keys from HashMap
	
	System.out.println(hm.keySet());
	
	//Get all the values from HashMap 
	
	System.out.println(hm.values());
	
	//get all Keys and Values Together 
	
	System.out.println(hm.entrySet());
	
	//Reading data from HashMap 
	
	//1. Using each loop 
	
	/*
	for(int k:hm.keySet())
	{
		System.out.println(k+"     "+hm.get(k));
	}
	*/
	
	//2.Using Iterator 
	
	Iterator<Entry<Integer,String>> it =hm.entrySet().iterator();
	
	while(it.hasNext())
	{
		
		Entry<Integer,String> entry = it.next();
		System.out.println(entry.getKey()+ "     "+entry.getValue());
	}
	
		
	//Clear Everthing 
	
	hm.clear();
	
	System.out.println(hm.isEmpty());
		
	}

}
