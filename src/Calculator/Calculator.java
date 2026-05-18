// Calculator.java
package Calculator;

public class Calculator {

    // Addition Methods (Method Overloading)
    public int addition(int a, int b) {
        return a + b;
    }

    public int addition(int a, int b, int c) {
        return a + b + c;
    }

    public int addition(int a, int b, int c, int d) {
        return a + b + c + d;
    }

    // Multiplication Methods (Method Overloading)
    public int multiplication(int a, int b) {
        return a * b;
    }

    public int multiplication(int a, int b, int c) {
        return a * b * c;
    }

    public int multiplication(int a, int b, int c, int d) {
        return a * b * c * d;
    }
}