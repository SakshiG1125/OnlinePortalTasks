package portal.task10;

public class ShortestWord {
	public static void main(String[] args) {

		String str = "Java is a programming language";
		String[] words = str.split(" ");

		String shortest = words[0]; // Change 1: start with words[0] instead of ""

		for (int i = 0; i < words.length; i++) {
			if (words[i].length() < shortest.length()) { // Change 2: '<' instead of '>'
				shortest = words[i];
			}
		}

		System.out.println("Shortest word: " + shortest);

	}
}