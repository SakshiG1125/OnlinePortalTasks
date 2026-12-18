package portal.task10;
//Basic Level – String Programs: Reverse a string without using built-in reverse methods.

public class StringReverse {
	public static void main(String[] args) {
		String str = "Hello Java";
		String rev = "";
		
		for(int i = str.length()-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}
		System.out.println(rev);
		
		

}
}
