package day10;

public class Employee {
	
	int emp_id;
	String name;
	String designation;
	int salary;
	
	void display()
	{
		System.out.println("Print Employee Data: ");
		System.out.println("Employee_id: " +emp_id);
		System.out.println("Employee_name: " +name);
		System.out.println("Employee Desingation: " +designation);
		System.out.println("Employee Salary: " +salary);
	}
	
}

/*
 * public static void main(String[] args) {
 * 
 * 
 * Employee emp1 = new Employee(); emp1.emp_id= 001; emp1.name=
 * "Pranav Singh Kachwah"; emp1.designation = "QA Lead"; emp1.salary= 50000;
 * 
 * emp1.display();
 * 
 * Employee emp2 = new Employee(); emp2.emp_id= 002;
 * emp2.name="Vinay Singh Baghel"; emp2.designation ="Development Lead";
 * emp2.salary= 110000;
 * 
 * emp2.display();
 * 
 * Employee emp3= new Employee(); emp3.emp_id=003;
 * emp3.name="Hemant Singh Parihar"; emp3.designation="Full Stack Developer";
 * emp3.salary=650000;
 * 
 * emp3.display();
 * 
 * 
 * 
 * 
 * }
 * 
 * }
 */