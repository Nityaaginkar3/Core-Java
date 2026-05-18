package FunctionalInterface;

public class AdditionImpl {
	
	public static void main(String[] args) {
		 FIAddition f = ( a , b) -> {
			 System.out.println(a+b);
		 };
		f.addition(25, 30);	 
	}

//	@Override
//	public void addition(int a, int b) {
//		System.out.println(a+b);
		
//	}

}
