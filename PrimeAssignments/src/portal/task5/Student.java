package portal.task5;

public class Student {
	private int rollNo;
	private String name;
	private String address;
	private String course;

	public Student() {
		

	}

	public Student(String name) {
		super();

		this.name = name;
	}

	public Student(int rollNo, String name, String course) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.course = course;
	}

	public Student(String name, String address) {
		super();

		this.name = name;
		this.address = address;
	}

	public Student(int rollNo, String name, String address, String course) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.address = address;
		this.course = course;
	}
	
	 public void displayDetails() {
	        System.out.println("Roll No : " + rollNo);
	        System.out.println("Name    : " + name);
	        System.out.println("Course  : " + course);
	        System.out.println("Address   : " + address);
	        System.out.println("---------------------------");
	    }
	

}
