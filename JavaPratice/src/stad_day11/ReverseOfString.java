package stad_day11;

public class ReverseOfString {

	public static void main(String[] args) {

		String s= "Hello this is my class", rev=" ";
		
		char ch;
		int count = 0;
		
		for(int i=0;i<s.length();i++)
		{
			ch=s.charAt(i);
			rev = ch + rev;
			//System.out.println(ch);
			
			if(ch==' ')
			{
				count++;
			}
			System.out.println(rev);
			System.out.println(count);
			
		
	}

}
	
}
