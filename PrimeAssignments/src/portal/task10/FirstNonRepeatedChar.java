package portal.task10;

// Find the first non-repeated character in a string.
public class FirstNonRepeatedChar {

	public static void main(String[] args) {
		String str = "character";
		

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			int count = 0;

			for (int j = 0; j < str.length(); j++) {
				char ch1 = str.charAt(j);

				if (ch == ch1) {
					count++;
				}
			}
			if (count == 1) {
				System.out.println(ch);
				break;
			}
		}
	}

}
