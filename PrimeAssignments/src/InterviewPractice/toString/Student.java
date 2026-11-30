package InterviewPractice.toString;

public class Student {

	int rollNo;
	String name;
	String address;

	Student(int r, String n, String add) {
		rollNo = r;
		name = n;
		address = add;
	}

	@Override
	public String toString() {
		return rollNo + " " + name + " " + address;
	}

	public static void main(String[] args) {
		Student st = new Student(32, "Raja", "PCMC");
//			st.rollNo=10;
//			st.name="Radha";
//			st.address="Pune";

		System.out.println(st);

	}

}
