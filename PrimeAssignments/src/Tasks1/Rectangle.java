package Tasks1;
//3. Write a Java program to create a class Rectangle to calculate the area and perimeter.

import java.util.Scanner;

public class Rectangle {

	public void ScannerMethod() {

		System.out.println("Perimeter and Area calculation of Rectangle");

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Length: ");
		int l = sc.nextInt();

		System.out.println("Enter Breadth: ");
		int b = sc.nextInt();

		System.out.println("Perimeter of Rectangle " + (2 * (l + b)));

		System.out.println("Area of Rectangle: " + (l * b));
		sc.close();
	}

	public static void main(String[] args) {
		Rectangle rectangle = new Rectangle();
		rectangle.ScannerMethod();

	}

}

//int l = 5;
//int b= 6;
//
//public void perimeter() {
//	System.out.println("Perimeter of Rectangle: "+(2*(l+b)));
//	
//}
//public void area() {
//	System.out.println("Area of Rectangle: "+(l*b));
//	
//}
//
//
//public static void main(String[] args) {
//	Rectangle Rectangle= new Rectangle();
//	Rectangle.area();
//	Rectangle.perimeter();
//	
//	
//	}
