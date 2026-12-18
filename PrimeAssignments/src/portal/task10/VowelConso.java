package portal.task10;

public class VowelConso {
	public static void main(String[] args) {
		String str = "I love to play football";
		int vowels = 0;
		int consonants = 0;

		for (int i = 0; i <str.length(); i++) {
			char ch = str.charAt(i);

			if (ch >= 'a' && ch <= 'z' || ch >= 'A' && ch <= 'Z') {
				if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
						|| ch == 'O' || ch == 'U') {
					vowels++;

				} else {
					consonants++;
				}
			}

		}
		System.out.println("Vowels: " + vowels);
		System.out.println("Consonants: " + consonants);
	}

}
