package portal.task10;
//Swap two strings without using a third variable.
public class SwapString {
	public static void main(String[] args) {
		String a = "Hello";
		String b = "Java";
		
		a=a+b;
		b=a.substring(0, a.length()-b.length());
		a=a.substring(b.length());
		
		System.out.println(a);
		System.out.println(b);
		
	}

}
