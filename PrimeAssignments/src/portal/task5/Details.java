package portal.task5;

public class Details {
	public static void main(String[] args) {
		Student s = new Student();
		Student s1=new Student("Sakhii");
		Student s2= new Student("Radha", "Pune");
		Student s3 = new Student(21, "Rahul", "Java");
		Student s4 = new Student(23, "Priya", "Python", "PCMC");
		
		s.displayDetails();
		s1.displayDetails();
		s2.displayDetails();
		s3.displayDetails();
		s4.displayDetails();
		
	}

}
