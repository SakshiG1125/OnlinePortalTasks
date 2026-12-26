package portal.task10;
//: Remove duplicate characters from a string.
public class RemoveDuplicate {
	public static void main(String[] args) {
		String str= "swiss";
		char[] ch = str.toCharArray();
		String result = "";
		
		for(int i =0;i<ch.length;i++) {
			if(ch[i]=='0') {
				continue;
			}
			result = result+ch[i];
			for(int j =i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					ch[j]='0';
				}
			}
		}
		System.out.println(result);
	}

}
