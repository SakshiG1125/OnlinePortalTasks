package portal.task10;

//Find and display duplicate characters in a string.
public class DuplicateChar {
	public static void main(String[] args) {
		String str = "programming";
		char[] ch = str.toCharArray();
		System.out.println("Duplicate characters: ");
		for (int i = 0; i < ch.length; i++) {
			if (ch[i] == '0' || ch[i] == ' ') {
				continue;
			}
			int count = 1;
			for (int j = i + 1; j < ch.length; j++) {
				if (ch[i] == ch[j]) {
					count++;
					ch[j] = '0';
				}
			}
			if (count > 1) {

				System.out.println(ch[i] + " " + count);
			}
		}

	}

}
