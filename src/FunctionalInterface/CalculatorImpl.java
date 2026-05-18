package FunctionalInterface;

public class CalculatorImpl {
	
	public static void main(String[] args) {
		 FICalculator substraction = (a, b) ->{
			 System.out.println(a-b);
		 };
		 substraction.operation(50, 40);
		 
		 FICalculator addition = (a, b) ->{
			 System.out.println(a+b);
		 };
		 addition.operation(50, 50);
		 
		 FICalculator multiplication = (a, b)->{
			 System.out.println(a*b);
		 };
		 multiplication.operation(5, 5);
		 
		 FICalculator division = (a, b)->{
			 System.out.println(a/b);
		 };
		 division.operation(100, 2);
	}
     
	
}
