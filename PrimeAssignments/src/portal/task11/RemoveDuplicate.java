package portal.task11;
//Write a program to remove duplicate elements from an array.

public class RemoveDuplicate {
	public static void main(String[] args) {
		int[] arr = {10,30,50,20,30,10,20,20};
		
		for(int i = 0;i<arr.length;i++) {
			for(int j =i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					arr[j]=-1;
				}
			}
		}
		System.out.println("Array without duplictes:");
		for(int i =0;i<arr.length;i++) {
			if(arr[i]!=-1) {
				System.out.println(arr[i]);
			}
		}
	}
	

}
