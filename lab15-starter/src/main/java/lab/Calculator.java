package lab;

/**
 * Simple Calculator utility class.
 * Provides basic arithmetic operations.
 */
public class Calculator {

    /**
     * Adds two integers.
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts b from a.
     */
    public int subtract(int a, int b) {
        return a - b;
    }

    /**
     * Multiplies two integers.
     */
    public int multiply(int a, int b) {
        return a * b;
    }

    /**
     * Divides a by b.
     * 
     * @throws ArithmeticException if b is zero
     */
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }

    /**
     * Returns the absolute value of n.
     */
    public int abs(int n) {
        return Math.abs(n);
    }

    /**
     * Returns the maximum of two integers.
     */
    public int max(int a, int b) {
        return Math.max(a, b);
    }
}
