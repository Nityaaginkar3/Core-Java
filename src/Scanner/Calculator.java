package Scanner;

import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		// add
		
		System.out.println("Enter value of a : ");
		int  a = sc.nextInt();
		System.out.println("Value of a " +a);
		
		System.out.println("Enter value of b : ");
		int b = sc.nextInt();
		System.out.println("Value of b " +b);
		Calculator c = new Calculator();
		c.printSum(a,b);
		
		// sub
		
		System.out.println("Enter value of a1 : ");
		int  a1 = sc.nextInt();
		System.out.println("Value of a1 " +a1);
		
		System.out.println("Enter value of b1 : ");
		int b1 = sc.nextInt();
		System.out.println("Value of b1 " +b1);
		Calculator c1 = new Calculator();
		c1.printSub(a1,b1);
		
		// mul
		System.out.println("Enter value of a2 : ");
		int  a2 = sc.nextInt();
		System.out.println("Value of a2 " +a2);
		
		System.out.println("Enter value of b2 : ");
		int b2 = sc.nextInt();
		System.out.println("Value of b2 " +b2);
		Calculator c2 = new Calculator();
		c2.printMul(a2,b2);
		
		// div

		System.out.println("Enter value of a3 : ");
		int  a3 = sc.nextInt();
		System.out.println("Value of a3 " +a3);
		
		System.out.println("Enter value of b3 : ");
		int b3 = sc.nextInt();
		System.out.println("Value of b3 " +b3);
		Calculator c3 = new Calculator();
		c3.printDiv(a3,b3);
		
	}
	
	public void printSum(int a, int b) {
		int sum = a+b;
		System.out.println("Addition is : " +sum);
	}
	
	public void printSub(int a1, int b1) {
		int sub  = a1-b1;
		System.out.println("Subtraction is : " +sub);
}
	public void printMul(int a2, int b2) {
		int mul  = a2*b2;
		System.out.println("Multiplication is : " +mul);
	
}
	public void printDiv(int a3, int b3) {
		int div  = a3/b3;
		System.out.println("Division is : " +div);
		
	}
	
}

	
	
	