package portal.task10;

// Find the character that occurs least frequently in a string.
public class MinCharFreq {
	public static void main(String[] args) {
		String str = "programming Java";
		char[] ch = str.toCharArray();
		int minCount = str.length() + 1;
		char minChar = ' ';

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
			if (count < minCount) {
				minCount = count;
				minChar = ch[i];
			}

		}
		System.out.println("Least frequent char: "+minChar+" "+"Count: "+minCount);

	}

}
