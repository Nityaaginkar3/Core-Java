// Demo.java
package Calculator;

import java.util.Scanner;

public class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator c;

        System.out.println("Enter the choice:");
        System.out.println("1 for Addition");
        System.out.println("2 for Multiplication");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                System.out.println("Welcome to Addition");
                System.out.println("Enter how many numbers you want to add (2,3,4):");

                c = new CalAddition();
                CalAddition ca = (CalAddition) c;

                int num = sc.nextInt();

                if (num == 2) {
                    System.out.println("Enter two numbers:");
                    System.out.println("Result = " +
                            ca.addition(sc.nextInt(), sc.nextInt()));

                } else if (num == 3) {
                    System.out.println("Enter 3 numbers:");
                    System.out.println("Result = " +
                            ca.addition(sc.nextInt(), sc.nextInt(), sc.nextInt()));

                } else if (num == 4) {
                    System.out.println("Enter 4 numbers:");
                    System.out.println("Result = " +
                            ca.addition(sc.nextInt(), sc.nextInt(),
                                    sc.nextInt(), sc.nextInt()));
                } else {
                    System.out.println("Invalid Input");
                }
                break;

            case 2:
                System.out.println("Welcome to Multiplication");
                System.out.println("Enter how many numbers you want to multiply (2,3,4):");

                c = new CalMultiplication();
                CalMultiplication cm = (CalMultiplication) c;

                int num2 = sc.nextInt();

                if (num2 == 2) {
                    System.out.println("Enter 2 numbers:");
                    System.out.println("Result = " +
                            cm.multiplication(sc.nextInt(), sc.nextInt()));

                } else if (num2 == 3) {
                    System.out.println("Enter 3 numbers:");
                    System.out.println("Result = " +
                            cm.multiplication(sc.nextInt(), sc.nextInt(), sc.nextInt()));

                } else if (num2 == 4) {
                    System.out.println("Enter 4 numbers:");
                    System.out.println("Result = " +
                            cm.multiplication(sc.nextInt(), sc.nextInt(),
                                    sc.nextInt(), sc.nextInt()));
                } else {
                    System.out.println("Invalid Input");
                }
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}