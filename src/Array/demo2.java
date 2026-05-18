package Array;

public class demo2 {

	public static void main(String[] args) {
		Object[] heteroArray = {12,"ss",23.33,false};
		System.out.println(heteroArray[3]);
		
		int[ ] rollNo = {11,12,13,14,15}; 
		System.out.println(rollNo.length);
		
		for(int i = 0; i < rollNo.length; i++  ) {
			System.out.println(rollNo[i]);
		}
		 for(int i = rollNo.length-1; i >= 0; i-- ) {
			 System.out.println(rollNo[i]);
			
		 }
		 for(int i = 0; i < rollNo.length; i++) {
	            if(rollNo[i] % 2 == 0) {
	                System.out.println(rollNo[i]);
	            }

	}
	}
}
