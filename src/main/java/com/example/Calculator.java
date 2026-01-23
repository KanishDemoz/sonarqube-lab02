package com.example;

public class Calculator {

    public int calculate(int a, int b, Operation operation) {
        switch (operation) {
            case ADD:
                return add(a, b);

            case SUBTRACT:
                return subtract(a, b);

            case MULTIPLY:
                return multiply(a, b);

            case DIVIDE:
                return divide(a, b);

            case MODULO:
                return a % b;

            case POWER:
                return power(a, b);

            default:
                throw new IllegalStateException("Unexpected operation: " + operation);
        }
    }

    private int add(int a, int b) {
        return a + b;
    }

    private int subtract(int a, int b) {
        return a - b;
    }

    private int multiply(int a, int b) {
        return a * b;
    }

    private int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a / b;
    }

    private int power(int base, int exponent) {
        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    public enum Operation {
        ADD,
        SUBTRACT,
        MULTIPLY,
        DIVIDE,
        MODULO,
        POWER
    }
}
