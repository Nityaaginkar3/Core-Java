package LinearSearch;

public class LinearSearch {
	
	public static void main(String[] args) {
		
		int[] arr = {5,10,20,30};
		int key = 20;
		
		for(int i = 0; i<arr.length; i++) {
			if(arr[i] == key) {
				System.out.println("found at index"+i);
				
			}
		}
	}

}
