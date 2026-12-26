package portal.task10;
// Display the ASCII value of each character in a string.
public class AsciiValuePrint {
	public static void main(String[] args) {
		String str= "Hello Java";
		
		for(int i = 0;i<str.length();i++) {
			char ch = str.charAt(i);
			int ascii = (int)ch;
			
			System.out.println(ch+" "+ascii);
		}
		
		
	}

}
