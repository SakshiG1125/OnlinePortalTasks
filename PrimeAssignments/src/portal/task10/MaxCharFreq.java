package portal.task10;
//Find the character that occurs most frequently in a string.
public class MaxCharFreq {
	public static void main(String[] args) {
		String str = "programming";
		char[] ch = str.toCharArray();
		int maxCount = 0;
		char maxChar = ' ';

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
			if (count > maxCount) {
				maxCount = count;
				maxChar = ch[i];
			}

		}
		System.out.println("Least frequent char: "+maxChar+" "+"Count: "+maxCount);

	}

}


