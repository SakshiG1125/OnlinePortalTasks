package Tasks1;
//6.	Write a Java program to create a class Calculator to perform arithmetic operations.

public class ArithmeticCalci {
	
	public static void main(String[] args) {
		int i = 62;
		int j = 3;
		
		int add = i+j;
		System.out.println("Addition: "+add);
		
		int subs = i - j;
		System.out.println("Subtraction: "+subs);
		
		int multi =i*j;
		System.out.println("Multiplication: "+multi);
		
		
		if(j!=0) {
			System.out.println("Division: "+(i/j));
		}else {
			System.out.println("Cannot divide by zero ");
		}

		int mod = i%j;
		System.out.println("Modulo: "+mod);

		

	}
	
	

}
