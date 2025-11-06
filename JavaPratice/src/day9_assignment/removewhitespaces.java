package day9_assignment;

public class removewhitespaces {

	public static void main(String[] args) {
     
		String str = " Welcome      to      Java      Application ";
		
		str= str.replaceAll("\\s+", " ");
		{
			System.out.println(str);
		}
	}

}
