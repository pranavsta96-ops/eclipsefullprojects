package day11;

public class Student {
	
	int s_id;
	String s_name;
	char s_grade;
	
	void printstudent()
	{
		System.out.println(s_id+" , "+ s_name+ " , "+s_grade);
	}
	
	void setstudata(int id, String name, char g)
	{
		s_id=id; 
		s_name= name;
		s_grade = g;
		
	}
	
	Student(int id, String name, char g)
	{
		s_id = id;
		s_name= name;
		s_grade= g;
	}

}
