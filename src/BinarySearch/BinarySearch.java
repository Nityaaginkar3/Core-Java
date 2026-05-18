package BinarySearch;

public class BinarySearch {
	
	public static void main(String[] args) {
		int [] arr = {1,2,3,4,5};
		int key = 4;
		
		int left = 0, right = arr.length-1;
		
		while(left<=right) {
		int mid = (left+right)/2;
		
		if(arr[mid]==key) {
			System.out.println("found");
		
			break;
	}
		else if (arr[mid]<key) {
			left=mid+1;
		}
		else {
			right=mid-1;
		}
	}

}
}
