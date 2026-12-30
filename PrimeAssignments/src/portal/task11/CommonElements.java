package portal.task11;

//Write a program to find common elements between two arrays.s
public class CommonElements {
	public static void main(String[] args) {

		int[] arr1 = { 10, 90, 20, 50, 40 ,30};
		int[] arr2 = { 20, 80, 10, 70, 30 };

		System.out.println("Common elements in both arrays: ");
		for (int i = 0; i < arr1.length; i++) {
			for (int j = 0; j < arr2.length; j++) {
				if (arr1[i] == arr2[j] && arr1[i] != -1) {
					System.out.println(arr1[i]);

					int match = arr1[i];
					for (int k = 0; k < arr2.length; k++) {
						if (arr2[k] == match) {
							arr2[k] = -1;

						}
					}
					break;
				}
			}
		}

	}
}