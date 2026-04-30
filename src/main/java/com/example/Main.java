package com.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entry point for the application.
 */
public class Main {
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        LOG.info("Application started");

        Calculator calculator = new Calculator();

        LOG.info("Testing Calculator operations:");
        LOG.info("Add: 10 + 5 = {}", calculator.add(10, 5));
        LOG.info("Subtract: 10 - 5 = {}", calculator.subtract(10, 5));
        LOG.info("Multiply: 10 * 5 = {}", calculator.multiply(10, 5));
        LOG.info("Divide: 10 / 5 = {}", calculator.divide(10, 5));

        LOG.info("Application finished");
    }
}

