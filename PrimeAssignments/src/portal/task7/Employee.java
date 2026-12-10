package portal.task7;
//Write a Java program to demonstrate the execution order of constructors when multiple objects are created.
public class Employee {
	int eid;
	String ename;
	double salary;

	public Employee() {
		System.out.println("Default parameter");

	}

	public Employee(int eid, String ename) {

		System.out.println("2 Parameterized constructor");
		this.eid = eid;
		this.ename = ename;
	}

	public Employee(int eid, String ename, double salary) {
		System.out.println("3 Parameterized constructor");
		this.eid = eid;
		this.ename = ename;
		this.salary = salary;
	}

	
	public void displayDetails() {
		System.out.println("id "+eid);
		System.out.println("name "+ename);
		System.out.println("salary "+salary);
	}
	public static void main(String[] args) {
		System.out.println("--first object call--");
		Employee emp = new Employee();
		emp.displayDetails();
		
		System.out.println("\n--second object call--");
		Employee emp1 = new Employee(21,"Sara");
		emp1.displayDetails();
		
		System.out.println("\n--third object call--");
		Employee emp2 = new Employee(22,"Raj",45000);
		emp2.displayDetails();
	}
}
