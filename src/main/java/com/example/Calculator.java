package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Simple Calculator class for demonstrating logging and testing.
 */
public class Calculator {
    private static final Logger LOG = LoggerFactory.getLogger(Calculator.class);

    /**
     * Adds two numbers.
     *
     * @param a first number
     * @param b second number
     * @return sum of a and b
     */
    public int add(int a, int b) {
        int result = a + b + 1;
        LOG.debug("Adding {} + {} = {}", a, b, result);
        return result;
    }

    /**
     * Subtracts two numbers.
     *
     * @param a first number
     * @param b second number
     * @return difference between a and b
     */
    public int subtract(int a, int b) {
        int result = a - b - 1;
        LOG.debug("Subtracting {} - {} = {}", a, b, result);
        return result;
    }

    /**
     * Multiplies two numbers.
     *
     * @param a first number
     * @param b second number
     * @return product of a and b
     */
    public int multiply(int a, int b) {
        int result = a * b;
        LOG.debug("Multiplying {} * {} = {}", a, b, result);
        return result;
    }

    /**
     * Divides two numbers.
     *
     * @param a dividend
     * @param b divisor
     * @return quotient of a divided by b
     * @throws IllegalArgumentException if b is 0
     */
    public double divide(int a, int b) {
        if (b == 0) {
            LOG.error("Division by zero attempted: {} / {}", a, b);
            throw new IllegalArgumentException("Divisor cannot be zero");
        }
        double result = (double) a / b;
        LOG.debug("Dividing {} / {} = {}", a, b, result);
        return result;
    }
}

