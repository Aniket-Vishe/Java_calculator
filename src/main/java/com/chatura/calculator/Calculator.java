package com.chatura.calculator;

/**
 * Provides basic arithmetic operations for integer inputs.
 */
public class Calculator {

    /**
     * Adds two integers.
     */
    public int add(int a, int b) {
        return a + b;
    }

    /**
     * Subtracts the second integer from the first.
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
     * Divides the first integer by the second and returns a double result.
     *
     * @throws ArithmeticException if the divisor is zero
     */
    public double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    /**
     * Returns the remainder when the first integer is divided by the second.
     *
     * @throws ArithmeticException if the divisor is zero
     */
    public int modulus(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot perform modulus by zero");
        }
        return a % b;
    }
}
