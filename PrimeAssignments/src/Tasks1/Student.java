package Tasks1;

public class Student {
	// 1.Write a Java program to create a class Student with data members id and
	// name and display student details.

	int id ;
	String name ;

	public static void main(String[] args) {
		Student s =new Student();
		s.id=21;
		s.name= "Rajvi";
		
		System.out.println("ID: "+s.id+" "+"NAME: "+s.name);

	}
}
