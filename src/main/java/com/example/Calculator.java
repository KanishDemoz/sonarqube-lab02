package com.example;

public class Calculator {

    public int calculate(int a, int b, String op) {
        if ("add".equals(op) || "add-again".equals(op)) {
            return a + b;
        } else if ("sub".equals(op) || "sub-again".equals(op)) {
            return a - b;
        } else if ("mul".equals(op)) {
            return a * b;
        } else if ("div".equals(op)) {
            return b == 0 ? 0 : a / b;
        } else if ("mod".equals(op)) {
            return a % b;
        }
        return 0;
    }
}
