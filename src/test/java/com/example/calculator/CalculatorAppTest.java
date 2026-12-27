package com.example.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayOutputStream;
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
                        + "[<number3> for add]",
                runApp("add", "5"));
    }

    private static String runApp(String... args) {
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));
            CalculatorApp.main(args);
        } finally {
            System.setOut(originalOut);
        }
        return output.toString(StandardCharsets.UTF_8).trim();
    }
}
