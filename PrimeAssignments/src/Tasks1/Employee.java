package Tasks1;
//5.	Write a Java program to create a class Employee to store and display employee ID, name, and salary.

public class Employee {
	int id ;
	String name;
	double salary;

		
public void displayEmployeeDetails() {
	
	id=711;
	name="Pratik";
	salary=45000;
	
	System.out.println(id+" "+name+" "+salary);

}

public static void main(String[] args) {
	Employee emp = new Employee();
	emp.displayEmployeeDetails();
	
	
	
	
	
	
	
	
	
	
	
	
	
}
}
