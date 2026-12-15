package com.calculator;

/**
 * Provides basic double-precision arithmetic operations.
 */
public class Calculator {

    /**
     * Returns the sum of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a + b
     */
    public double add(double a, double b) {
        return a + b;
    }

    /**
     * Returns the difference of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a - b
     */
    public double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Returns the product of two numbers.
     *
     * @param a first operand
     * @param b second operand
     * @return a * b
     */
    public double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Returns the quotient of two numbers.
     *
     * @param a dividend
     * @param b divisor
     * @return a / b
     * @throws IllegalArgumentException if divisor is zero
     */
    public double divide(double a, double b) {
        if (b == 0.0) {
            throw new IllegalArgumentException("Cannot divide by zero.");
        }
        return a / b;
    }
}
