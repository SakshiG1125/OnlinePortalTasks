package portal.task10;
// Check whether one string is a rotation of another string.
public class StringRotation {
	public static void main(String[] args) {
		String a= "abcd";
		String b= "cdab";
		
		if(a.length()!=b.length() || a.isEmpty()) {
			System.out.println("Not rotation");
			return;
		}
		
		String combine = a+a;
		if(combine.contains(b)) {
			System.out.println("Is rotation");
		}else {
			System.out.println("Not rotation");

		}
	}

}
