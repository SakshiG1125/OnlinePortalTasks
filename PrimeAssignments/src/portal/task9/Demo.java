package portal.task9;
//Write a Java program to demonstrate a method that returns a value.

public class Demo {

	int add() {
		int a = 10;
		int b = 20;

		return a + b;
	}

	public static void main(String[] args) {

		Demo d = new Demo();

		int result = d.add();

		System.out.println("Addition: " + result);
	}
}
