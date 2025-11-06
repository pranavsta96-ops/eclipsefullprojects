package day9_assignment;

public class removejunk {

	public static void main(String[] args) {

		String s= "$%##@@!###$pranav311296";
		
		s= s.replaceAll("[^a-z0-9]", "");
		
		System.out.println(s);
		
		
		
		
	}

}
