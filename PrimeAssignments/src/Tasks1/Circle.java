package Tasks1;
//	Write a Java program to create a class Circle to calculate its area and circumference
public class Circle {
	
	public static void main(String[] args) {
	double radius = 6;
		System.out.println("--Area and Circumfernce of Circle--");
		System.out.println("Radius "+radius);
		
		System.out.println("Area of circle: "+(Math.PI*radius*radius));
		
		System.out.println("Circumfernce of circle: "+(2* Math.PI*radius));
	}

}
