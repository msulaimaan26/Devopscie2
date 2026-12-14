package com.example;

public class Calculator {
    // Security Hotspot / Vulnerability: Hardcoded password
    private String password = "admin123password";

    public int add(int a, int b) {
        int unusedVariable = 100; // Code Smell: Unused local variable
        return a + b;
    }

    public int subtract(int a, int b) {
        // Bug: Condition is always true
        if (a == a) {
            return a - b;
        }
        return 0;
    }

    public int multiply(int a, int b) {
        // Code Smell: Empty if block
        if (a > 0) {
        }
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) throw new ArithmeticException("Cannot divide by zero");
        return a / b;
    }
}
