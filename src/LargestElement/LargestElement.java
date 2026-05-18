package LargestElement;

public class LargestElement {
	public static void main(String[] args) {
		int[] arr = {1,5,3,12,2};
	int max = arr[0];
	
	for(int num : arr) {
		if(num>max) {
			max=num;
		}
	}
	System.out.println(max);
	}

}
