package com.example.calculator;

public final class Calculator {
    private Calculator() {
    }

    public static double add(double first, double second) {
        return first + second;
    }

    public static double add(double first, double second, double third) {
        double result = first + second + third;
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Result must be finite.");
        }
        return result;
    }

    public static double subtract(double first, double second) {
        return first - second;
    }

    public static double multiply(double first, double second) {
        return first * second;
    }

    public static double multiply(double first, double second, double third) {
        return first * second * third;
    }

    public static double divide(double first, double second) {
        if (second == 0.0) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        return first / second;
    }
}
