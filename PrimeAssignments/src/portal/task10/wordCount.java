package portal.task10;
// Count the number of words in a sentence.
public class wordCount {
	public static void main(String[] args) {
		String str = "Hello this sakhi speaking ";
		int count=0;
		
		for(int i=0;i<str.length();i++) {
			char ch = str.charAt(i);
			
			if(ch!=' ' && (i==0 || str.charAt(i-1)==' ')){
				count++;
				
			}
			
		}
		System.out.println("Word Count: "+ count);
	}

}
