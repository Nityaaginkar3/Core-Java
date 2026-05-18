package ConditionalStatement;

public class Demo2 {
	
	public static void main(String[] args) {
		int a = 44;
		
		if (a %2 == 0) {
			System.out.println("It is even number");
			
			if (a % 10 == 0) {
				System.out.println("Number is divisible by 10");
			} else{
				System.out.println("It is not divisible by 10");
			} 
			}else {
				System.out.println("It is odd number");
			
		}
	}

}
