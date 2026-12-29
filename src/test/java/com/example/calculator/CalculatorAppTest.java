package com.example.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorAppTest {
    @ParameterizedTest
    @CsvSource({
        "add, 5, 6, 'Result: 11.0'",
        "subtract, 5, 6, 'Result: -1.0'",
        "multiply, 5, 6, 'Result: 30.0'",
        "divide, 12, 3, 'Result: 4.0'"
    })
    void runsNamedOperationsFromCommandLine(
            String operation, String first, String second, String expectedOutput) {
        assertEquals(expectedOutput, runApp(operation, first, second));
    }

    @Test
    void reportsDivisionByZeroFromCommandLine() {
        assertEquals("Error: Cannot divide by zero.", runApp("divide", "5", "0"));
    }

    @Test
    void addsThreeNumbersFromCommandLine() {
        assertEquals("Result: 7.0", runApp("add", "1", "2", "4"));
    }

    @Test
    void multipliesThreeNumbersFromCommandLine() {
        assertEquals("Result: 24.0", runApp("multiply", "2", "3", "4"));
    }

    @Test
    void promptsForThirdNumberWhenMultiplyingInteractively() {
        assertEquals(
                "Enter the first number: Choose an operation (+, -, *, /): "
                        + "Enter the second number: "
                        + "Enter the third number (or press Enter to skip): Result: 24.0",
                runAppWithInput("2\nmultiply\n3\n4\n"));
    }

    @Test
    void multipliesTwoNumbersInteractivelyWhenThirdNumberIsSkipped() {
        assertEquals(
                "Enter the first number: Choose an operation (+, -, *, /): "
                        + "Enter the second number: "
                        + "Enter the third number (or press Enter to skip): Result: 6.0",
                runAppWithInput("2\nmultiply\n3\n\n"));
    }

    @Test
    void multipliesTwoNumbersInteractivelyWhenThirdNumberIsAbsent() {
        assertEquals(
                "Enter the first number: Choose an operation (+, -, *, /): "
                        + "Enter the second number: Result: 6.0",
                runAppWithInput("2\nmultiply\n3\n"));
    }

    @Test
    void reportsInvalidOptionalThirdNumberInteractively() {
        assertEquals(
                "Enter the first number: Choose an operation (+, -, *, /): "
                        + "Enter the second number: "
                        + "Enter the third number (or press Enter to skip): "
                        + "Error: Please enter a valid number.",
                runAppWithInput("2\nmultiply\n3\nfour\n"));
    }

    @Test
    void reportsThreeNumberAdditionOverflowFromCommandLine() {
        assertEquals(
                "Error: Result must be finite.",
                runApp("add", "1e308", "1e308", "1e308"));
    }

    @Test
    void reportsInvalidNumbersFromCommandLine() {
        assertEquals("Error: Please enter a valid number.", runApp("add", "five", "6"));
    }

    @Test
    void reportsInvalidArgumentCountFromCommandLine() {
        assertEquals(
                "Usage: calc <add|subtract|multiply|divide> <number1> <number2> "
                        + "[<number3> for add or multiply]",
                runApp("add", "5"));
    }

    private static String runApp(String... args) {
        return runAppWithInput("", args);
    }

    private static String runAppWithInput(String input, String... args) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            CalculatorApp.main(args);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8).trim();
    }
}
