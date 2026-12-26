package portal.task10;
// Find all duplicate words in a sentence.
public class DuplicateString {

	public static void main(String[] args) {
		String str = "Orange is a fruit orange is a colour";
		String[] words = str.toLowerCase().split(" ");

		System.out.println("Duplicate words:");
		for (int i = 0; i < words.length; i++) {

			if (words[i] == "0" || words[i].isEmpty()) {
				continue;
			}

			int count = 1;
			for (int j = i + 1; j < words.length; j++) {

				if (words[i].equals(words[j])) {
					count++;
					words[j] = "0";
				}
			}
			if (count > 1) {
				System.out.println(words[i]);
			}
		}
	}
}
