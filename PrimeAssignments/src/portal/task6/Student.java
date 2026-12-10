package portal.task6;
//Write a Java program to initialize object data members using a constructor.
public class Student{
	
	int sid;
	String sname;
	int sage;
	String clg;
	String add;
	
	public Student(int id, String name, int age, String college, String address) {
		sid = id;
		sname =name;
		sage = age;
		clg = college ;
		add = address;
		
	}
	
	public void displayDetails() {
		System.out.println("Student Id:"+ sid);
		System.out.println("Student Name: "+sname);
		System.out.println("Student Age: "+sage);
		System.out.println("Student College:" +clg);
		System.out.println("Student Address: "+add );
	}
	
	public static void main(String[] args) {
		Student s = new Student(21,"Raj",22,"DY Patil,","PCMC");
		Student s1 = new Student(22, "Priya", 23, "Fergusson Clg", "Pune");
		s.displayDetails();
		System.out.println("\n--------------------------------\n");
		s1.displayDetails();
	}

}
