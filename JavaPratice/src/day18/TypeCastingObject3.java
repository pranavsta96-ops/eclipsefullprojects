package day18;

public class TypeCastingObject3 {

	public static void main(String[] args) {

		//Example1
		
		/*
		Object o = new String("Welcome");
		StringBuffer sb = (StringBuffer) o; //Rule 1- yes, Rule 2- yes, Rule 3 - no 
		*/
		
		//Example2
		
		/*
		String s = new String("Welcome");
		StringBuffer sb = (StringBuffer) s; //Rule 1- failed
		*/
		
		//Example3
		
		/*
		Object o = new String("Welcome");
		StringBuffer sb = (StringBuffer) o; //Rule1- Pass, Rule2- pass, Rule3 - Failed 
		*/
		
		//Example4
		
		/*
		Object o = new String("Welcome");
		StringBuffer sb = (String) o; //Rule 1- Pass, Rule2- Fail
		*/
		
		//Example5
		
		/*
		String s = new String("Welcome");
		StringBuffer sb = (String) s; //Rule1- Pass, Rule2- Fail
		*/
		
		//Example6
		
		/*
		Object o = new String("Welcome");
		StringBuffer sb= (StringBuffer) o; //Rule 1- Pass, Rule2- pass, Rule3- Failed
		*/
		
		//Example7
		
		Object o = new String("Welcome");
		String s = (String) o; // Rule1- Pass, Rule2- Pass, Rule3- Pass
		System.out.println(s);
		
		
		
		
		
		
		
		
	}

}
