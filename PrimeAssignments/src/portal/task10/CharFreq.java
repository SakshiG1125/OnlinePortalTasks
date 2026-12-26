package portal.task10;
//Find the frequency of each character in a string.
public class CharFreq {
	public static void main(String[] args) {
		String str = "repeated";
		char[] ch = str.toCharArray();
		
		for(int i =0;i<ch.length;i++) {
			if(ch[i]=='0' || ch[i]==' ') {
				continue;
			}
			int count=1;
			for(int j = i+1;j<ch.length;j++) {
				if(ch[i]==ch[j]) {
					count++;
					ch[j]='0';
				}
				
			}
			System.out.println(ch[i]+":"+count);
		}
	}

}
