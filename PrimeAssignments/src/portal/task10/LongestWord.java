package portal.task10;
// Find the longest word in a sentence.
public class LongestWord {
	public static void main(String[] args) {
		String str = "Java is a programming language";
		String[] word=str.split(" ");
		String longest = "";
		
		for(int i =0;i<word.length;i++ ) {
			if(word[i].length()>longest.length()) {
				longest=word[i];
			}
		}
		System.out.println("Longest Word: "+longest);
		System.out.println("Length: "+longest.length());
	}

}
