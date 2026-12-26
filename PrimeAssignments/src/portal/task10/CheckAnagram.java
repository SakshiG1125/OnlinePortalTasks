package portal.task10;

//Check whether two given strings are anagrams.
public class CheckAnagram {
	public static void main(String[] args) {
		String str1 = "silent";
		String str2 = "listen";
		char[] ch1 = str1.toCharArray();
		char[] ch2 = str2.toCharArray();

		if (str1.length() != str2.length()) {
			System.out.println("Not Anagram");
			return;
		}

		int count = 0;
		for (int i = 0; i < ch1.length; i++) {
			for (int j = 0; j < ch2.length; j++) {
				if (ch1[i] == ch2[j]) {
					count++;
					ch2[j] = '0';
					break;
				}
			}
		}
		if (count == ch1.length) {
			System.out.println("Is anagram");
		} else {
			System.out.println("Not anagram");

		}

	}
}
