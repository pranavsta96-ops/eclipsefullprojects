package day11;

public class Student_Main {

	public static void main(String[] args) {

		//Assign data using object reference
		//Student obj1= new Student();
		/*obj1.s_id=001;
		obj1.s_name="Pranav Singh";
		obj1.s_grade='A';
		obj1.printstudent(); */
		
		//Assign data using user defined method
		/*obj1.setstudata(001, "Pranav Singh", 'A');
		obj1.printstudent();*/
		
		//Assign Data using Constructor
		
		Student con= new Student(001,"Pranav", 'A');
		con.printstudent();
	}

}
