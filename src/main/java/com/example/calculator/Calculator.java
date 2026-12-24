package com.example.calculator;

public final class Calculator {
    private Calculator() {
    }

    public static double add(double first, double second) {
        return first + second;
    }

    public static double subtract(double first, double second) {
        return first - second;
    }

    public static double multiply(double first, double second) {
        return first * second;
    }

    public static double divide(double first, double second) {
        if (second == 0.0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return first / second;
    }
}
