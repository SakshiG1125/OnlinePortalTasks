package portal.task10;

//Reverse the order of words in a sentence.
public class ReverseOrder {
	public static void main(String[] args) {

		String str = "Hello World";
		String[] word = str.split(" ");
		String rev = "";
		
		for(int i= word.length-1;i>=0;i--) {
			rev = rev+word[i];
			if(i>0) {
				rev = rev+" ";
			}
		}
		System.out.println(rev);

	}
}
