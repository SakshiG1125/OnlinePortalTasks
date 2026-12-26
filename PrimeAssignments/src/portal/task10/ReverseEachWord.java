package portal.task10;

// Reverse each word in a sentence while keeping the word order unchanged.
public class ReverseEachWord {
	public static void main(String[] args) {
		
		String str = "Hello World";
		String[] words = str.split(" ");
		String reverse = "";

		for (String word : words) {
			for (int i = word.length() - 1; i >= 0; i--) {
				reverse = reverse + word.charAt(i);

			}
			reverse = reverse + " ";
		}
		System.out.println(reverse);
			
		

	}
}
