package portal.task10;

public class RemoveWhiteSpace {
	public static void main(String[] args) {
		String str = "I like coding in java.";
		String result ="";
		
		for(int i = 0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(ch!=' ') {
				result = result+ch;
			}
					
		}
		System.out.println("Original String: "+str);
		System.out.println("Result String: "+result);
	}
}
