package com.example.calculator;

import java.util.Optional;
import java.util.Scanner;

public final class CalculatorApp {
    private CalculatorApp() {
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            runCommand(args);
            return;
        }

        runInteractive();
    }

    private static void runCommand(String[] args) {
        if (args.length == 4
                && (args[0].equals("add")
                        || args[0].equals("+")
                        || args[0].equals("multiply")
                        || args[0].equals("*"))) {
            try {
                double first = parseNumber(args[1]);
                double second = parseNumber(args[2]);
                double third = parseNumber(args[3]);
                double result = switch (args[0]) {
                    case "add", "+" -> Calculator.add(first, second, third);
                    case "multiply", "*" -> Calculator.multiply(first, second, third);
                    default -> throw new IllegalArgumentException(
                            "Unsupported operation: " + args[0]);
                };
                System.out.println("Result: " + result);
            } catch (ArithmeticException | IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
            return;
        }

        if (args.length != 3) {
            System.out.println(
                    "Usage: calc <add|subtract|multiply|divide> <number1> <number2> "
                            + "[<number3> for add or multiply]");
            return;
        }

        try {
            double first = parseNumber(args[1]);
            double second = parseNumber(args[2]);
            double result = calculate(args[0], first, second);
            System.out.println("Result: " + result);
        } catch (ArithmeticException | IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void runInteractive() {
        try (Scanner scanner = new Scanner(System.in)) {
            Double first = readNumber(scanner, "Enter the first number: ");
            if (first == null) {
                return;
            }

            System.out.print("Choose an operation (+, -, *, /): ");
            if (!scanner.hasNextLine()) {
                System.out.println("Error: No operation was provided.");
                return;
            }
            String operation = scanner.nextLine().trim();

            Double second = readNumber(scanner, "Enter the second number: ");
            if (second == null) {
                return;
            }

            try {
                double result;
                if (operation.equals("multiply") || operation.equals("*")) {
                    Optional<Double> third = readOptionalNumber(
                            scanner,
                            "Enter the third number (or press Enter to skip): ");
                    result = third.isPresent()
                            ? Calculator.multiply(first, second, third.get())
                            : Calculator.multiply(first, second);
                } else {
                    result = calculate(operation, first, second);
                }
                System.out.println("Result: " + result);
            } catch (ArithmeticException | IllegalArgumentException exception) {
                System.out.println("Error: " + exception.getMessage());
            }
        }
    }

    private static Optional<Double> readOptionalNumber(Scanner scanner, String prompt) {
        if (!scanner.hasNextLine()) {
            return Optional.empty();
        }

        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        if (input.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(parseNumber(input));
    }

    private static Double readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println("Error: No number was provided.");
            return null;
        }

        try {
            return parseNumber(scanner.nextLine().trim());
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
            return null;
        }
    }

    private static double parseNumber(String input) {
        double number;
        try {
            number = Double.parseDouble(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Please enter a valid number.", exception);
        }

        if (!Double.isFinite(number)) {
            throw new IllegalArgumentException("Please enter a finite number.");
        }
        return number;
    }

    private static double calculate(String operation, double first, double second) {
        return switch (operation) {
            case "add", "+" -> Calculator.add(first, second);
            case "subtract", "-" -> Calculator.subtract(first, second);
            case "multiply", "*" -> Calculator.multiply(first, second);
            case "divide", "/" -> Calculator.divide(first, second);
            default -> throw new IllegalArgumentException("Unsupported operation: " + operation);
        };
    }
}
