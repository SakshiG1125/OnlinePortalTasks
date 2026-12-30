package portal.task11;

//Write a program to find duplicate elements in an array.
public class FindDuplicate {
	public static void main(String[] args) {
		int[] arr = { 10, 30, 50, 20, 30, 10, 20, 20 };

		System.out.println("Duplicates in array: ");
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == -1) {
				continue;
			}

			int count = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					count++;
					arr[j] = -1;
				}
			}
			if (count > 1) {
				System.out.println(arr[i]);
			}
		}

	}
}
