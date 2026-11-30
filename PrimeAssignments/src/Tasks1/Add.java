package Tasks1;
import java.util.Scanner; 
//2. Write a Java program to create a class Addition to add two numbers.

public class Add {
//	int a;
//	int b;
//	public static void main(String[] args) {
//		Add add=new Add();
//		add.a=100;
//		add.b=20;
//		
//		System.out.println("Addition: ");
//		System.out.println(add.a+add.b);

	public static void main(String[] args) {
		
		System.out.println("Addition");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter num1: ");
		int num1=sc.nextInt();
		
		System.out.println("Enter num2: ");
		int num2=sc.nextInt();
		
		System.out.println("Addition of num1& num2: "+(num1+num2));
		
		
	}

}
