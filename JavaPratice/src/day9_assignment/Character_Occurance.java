package day9_assignment;

public class Character_Occurance {

	public static void main(String[] args) {

		String s =  "Welcome to java application";

		
		int totalcount= s.length();
		
		int totalcount_afterRemove= s.replace("a", "").length();
		
		int count = totalcount - totalcount_afterRemove;
		
		System.out.println("Number of occurance of a: " + count);
		
		
	}

}
