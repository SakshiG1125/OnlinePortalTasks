package portal.task4;

//Constructor overloadong
public class ConstOverloadingExample {
	ConstOverloadingExample() {
		System.out.println("--Default Constructor--");
	}

	// Parameter is int->
	ConstOverloadingExample(int i) {
		System.out.println("--Single parameter--");
		System.out.println(i);
	}

	// 2 Parameters name and boolean
	ConstOverloadingExample(String s, boolean flag) {
		System.out.println("--Two parameter--");
		System.out.println(s + " " + flag);
	}

	// 3 Parameters char, int, double
	ConstOverloadingExample(char ch, int j, double k) {
		System.out.println("--3 parameter--");
		System.out.println(ch + " " + j + " " + k);
	}

	public static void main(String[] args) {
		ConstOverloadingExample task = new ConstOverloadingExample();

		ConstOverloadingExample t1 = new ConstOverloadingExample(50);
		ConstOverloadingExample t2 = new ConstOverloadingExample("Sara", true);
		ConstOverloadingExample t3 = new ConstOverloadingExample('A', 12, 39.50);

	}

}
