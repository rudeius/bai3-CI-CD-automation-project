package com.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Unit tests for the Calculator class.
 */
public class CalculatorTest {

    private Calculator calculator;

    @Before
    public void setUp() {
        calculator = new Calculator();
    }

    @Test
    public void testAdd() {
        assertEquals(15, calculator.add(10, 5));
        assertEquals(0, calculator.add(-5, 5));
        assertEquals(-15, calculator.add(-10, -5));
    }

    @Test
    public void testSubtract() {
        assertEquals(5, calculator.subtract(10, 5));
        assertEquals(0, calculator.subtract(5, 5));
        assertEquals(-5, calculator.subtract(5, 10));
    }

    @Test
    public void testMultiply() {
        assertEquals(50, calculator.multiply(10, 5));
        assertEquals(0, calculator.multiply(0, 5));
        assertEquals(-50, calculator.multiply(-10, 5));
    }

    @Test
    public void testDivide() {
        assertEquals(2.0, calculator.divide(10, 5), 0.01);
        assertEquals(1.0, calculator.divide(5, 5), 0.01);
        assertEquals(0.5, calculator.divide(5, 10), 0.01);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDivideByZero() {
        calculator.divide(10, 0);
    }

    @Test
    public void testComplexCalculation() {
        // Test: (10 + 5) * 2 - 10 / 5 = 15 * 2 - 2 = 30 - 2 = 28
        int result1 = calculator.add(10, 5);
        int result2 = calculator.multiply(result1, 2);
        double result3 = calculator.divide(10, 5);
        int finalResult = calculator.subtract(result2, (int) result3);

        assertEquals(28, finalResult);
    }
}

