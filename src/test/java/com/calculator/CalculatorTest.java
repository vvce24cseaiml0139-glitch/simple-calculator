package com.calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {

    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void addPositiveNegativeAndZero() {
        assertEquals(8.0, calculator.add(5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.add(-5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.add(-5.0, -3.0), DELTA);
        assertEquals(5.0, calculator.add(5.0, 0.0), DELTA);
    }

    @Test
    void subtractPositiveNegativeAndZero() {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), DELTA);
        assertEquals(-8.0, calculator.subtract(-5.0, 3.0), DELTA);
        assertEquals(-2.0, calculator.subtract(-5.0, -3.0), DELTA);
        assertEquals(5.0, calculator.subtract(5.0, 0.0), DELTA);
    }

    @Test
    void multiplyPositiveNegativeAndZero() {
        assertEquals(15.0, calculator.multiply(5.0, 3.0), DELTA);
        assertEquals(-15.0, calculator.multiply(-5.0, 3.0), DELTA);
        assertEquals(15.0, calculator.multiply(-5.0, -3.0), DELTA);
        assertEquals(0.0, calculator.multiply(5.0, 0.0), DELTA);
    }

    @Test
    void dividePositiveNegativeAndZeroDividend() {
        assertEquals(2.5, calculator.divide(5.0, 2.0), DELTA);
        assertEquals(-2.5, calculator.divide(-5.0, 2.0), DELTA);
        assertEquals(2.5, calculator.divide(-5.0, -2.0), DELTA);
        assertEquals(0.0, calculator.divide(0.0, 5.0), DELTA);
    }

    @Test
    void divideByZeroThrowsIllegalArgumentException() {
        IllegalArgumentException positiveZeroEx = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, 0.0)
        );
        assertEquals("Cannot divide by zero.", positiveZeroEx.getMessage());

        IllegalArgumentException negativeZeroEx = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.divide(10.0, -0.0)
        );
        assertEquals("Cannot divide by zero.", negativeZeroEx.getMessage());
    }
}
