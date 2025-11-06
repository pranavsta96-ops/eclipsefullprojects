package day10;

public class Student_Main {

	public static void main(String[] args) {
		
		//Creating Object with Reference Variable

		/*
		 * Student data= new Student();
		 * 
		 * data.Student_Id=001; data.Student_Name="Pranav Singh";
		 * data.Student_Grade='A'; data.PrintStudentData();
		 */
		
		//Creating object without reference variable 
		
		new Student();
		new Student().Student_Id=001;
		new Student().Student_Name="Pranav";
		new Student().Student_Grade='A';
		new Student().PrintStudentData();
		
		
	}

}
