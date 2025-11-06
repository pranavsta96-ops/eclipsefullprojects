package day8;

public class StringMethodsInJava {

	public static void main(String[] args) {

		String s = "Welcome";
		
		/*String s= new String ("Welcome");
		
		System.out.println(s); */
		
		// Length()= returns length of the string 
		
		/*String s= "Welcome";
		
       //method-1 to define length 
		
		//int i = s.length();
		
		//System.out.println(i);
	      
	   //Method-2 to define length 
		
		System.out.println(s.length()); */
		
		
		
		
		
		//Concate()= use to join strings
		
		String a= "Welcome";
		String b= " to java";
		String c= " Programming";
		
		//System.out.println(a+b);
		
	    // System.out.println(a+b+c);
		
		//System.out.println(a.concat(b).concat(c));
		//System.out.println(a+b.concat(c));
		//System.out.println("Welcome" + "to java".concat(c));
		
		
		
		
		//Trim()= remove spaces left and right side
		
		/*s= "    Welcome  ";
		
		System.out.println("Before triming length:" + s.length());
		
	  String  s1= s.trim();
	  
	  System.out.println("After Trimming Length:" + s1.length()); */
		
		
		
	  
	  //CharAT()= Returns a character based on index 
		
	//s = "Welcome";
	
	//System.out.println(s.charAt(3));
	
	
	//Contains()= returns true/false 
	
	//Checking the string is the part of main string 
	
	/*System.out.println(s.contains("Wel"));  //-- this should retun the true value 
	
	System.out.println(s.contains("Come"));  //-- this should return the false value 
	
	System.out.println(s.contains("come")); //-- this should retuns the true value */
	
	
	
	//equals(), equalsIgnorecase()--- compare the strings and retun true or false value 
	
	/*String s1= "Welcome";
	String s2= "Welcome";
	
	System.out.println(s1.equals(s2)); //- this retuns the true value
	
	System.out.println(s1.equals("welcome"));  //- this returns the false value 
	
	System.out.println(s1.equalsIgnoreCase("welcome")); //- this returns the true value 
	
	System.out.println(s1.equals("Welcom"));  //- this retuns the false value */
	
	
	
	//replace()= replace single character/ sequence of characters in the string 
	
	/*String s1= "Welcome to Selenium with Java";
	
	System.out.println(s1.replace('e', 'm')); // e replace with m 
	
	System.out.println(s1.replace("Java", "Python"));  // Java replace with Python */
	
	
	
	//substring() - extract substring from the main string 
	
	/*String s1= "Welcome";
	
	System.out.println(s.substring(3,7)); */
	
	
	
	//to upper case(), to lower case()
		
 /*String s1= "Welcome";
 
 System.out.println(s.toUpperCase()); 
 
 System.out.println(s.toLowerCase()); */
		

    //split()- Split/divide the string into multiple parts based on the delimeter 
		
		//Example-1 
		
		/*String s1= "pranav.sta96@gmail.com";
		
		String x[]= s1.split("@");
	
		
		System.out.println(x[0]);
	    System.out.println(x[1]); */
	    
	    //Example-2 (Replace) 
	    
	  /*  String amount = "$153,200";   //Want output 153200
	    
	    System.out.println(amount.replace("$","").replace(",","")); */
		
		
	    
	    //Example -3
		
		String s1= "pranav,pranav.sta96@gmail.com";
		
		String a1[]=s1.split(",");
		
		System.out.println(a1[0]);
		System.out.println(a1[1]);
		
		String a2[]= a1[1].split("@");
		System.out.println(a2[0]);
		System.out.println(a2[1]);
		
		String a3[]= a2[0].split("\\.");
		
		System.out.println(a3[0]);
		
	    
	    
	    
	    

	
	
	
	
	
	
	
	
	
	
	
	  
	  
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
