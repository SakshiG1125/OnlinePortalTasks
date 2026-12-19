package portal.task10;
//Count Alphabets, Digits and Special Characters in a String
public class Count {
	public static void main(String[] args) {
		String str = "Java@1234#Programming";
		int alpha = 0;
		int digits = 0;
		int sepecialCh=0;
		
		
		for(int i = 0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if((ch>='a' &&  ch<='z') || (ch>='A' &&  ch<='Z') ) {
				alpha++;
			}
			
			else if(ch>='0' &&  ch<='9') {
				digits++;
				
			}
			else {
				sepecialCh++;
			}
		}
		System.out.println("Alphabets: "+alpha);
		System.out.println("Digits: "+digits);
		System.out.println("Special Characters: "+sepecialCh);
	}
	

}
