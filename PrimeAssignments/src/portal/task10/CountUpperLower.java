package portal.task10;

// Count uppercase and lowercase characters in a string.
public class CountUpperLower {
	public static void main(String[] args) {
		
	String str = "Java Is A Programming Language";
	int upper = 0;
	int lower = 0;
	
	for(int i = 0;i<str.length();i++) {
		char ch = str.charAt(i);
		
		if(ch>='a' && ch<='z') {
			lower++;
		}else if(ch>='A' && ch<='Z') {
			upper++;
		}
	}
	System.out.println("UpperCase: "+upper);
	System.out.println("LowerCase: "+lower);
	}
}
