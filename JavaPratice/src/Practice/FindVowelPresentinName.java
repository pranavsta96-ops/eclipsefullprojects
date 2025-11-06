package Practice;

public class FindVowelPresentinName {

	public static void main(String[] args) {

		String name = "pranav";
		
		System.out.println("Vovel in the name: - ");
		
		for(int i=0;i<name.length();i++)
		{
			char c= name.charAt(i);
			if(c=='a'|| c=='e' ||c=='i'|| c=='o'||c=='u')
			{
				System.out.println(c + " ");
			}
		}
		
		
		
	}

}
