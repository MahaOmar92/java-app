package com.example.calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class CalculatorTest {
    @ParameterizedTest
    @CsvSource({
        "2, 3, 5",
        "-2, 3, 1",
        "0, 0, 0",
        "1.5, 2.25, 3.75"
    })
    void addsNumbers(double first, double second, double expected) {
        assertEquals(expected, Calculator.add(first, second), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({
        "1, 2, 4, 7",
        "-2, 3, 1, 2",
        "1.5, 2.25, 0.25, 4"
    })
    void addsThreeNumbers(double first, double second, double third, double expected) {
        assertEquals(expected, Calculator.add(first, second, third), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({
        "1e308, 1e308, 1e308",
        "-1e308, -1e308, -1e308"
    })
    void threeNumberAdditionOverflowThrowsAnArithmeticException(
            double first, double second, double third) {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> Calculator.add(first, second, third));
        assertEquals("Result must be finite.", exception.getMessage());
    }

    @ParameterizedTest
    @CsvSource({
        "5, 3, 2",
        "3, 5, -2",
        "0, 0, 0",
        "4.5, 1.25, 3.25"
    })
    void subtractsNumbers(double first, double second, double expected) {
        assertEquals(expected, Calculator.subtract(first, second), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({
        "2, 3, 6",
        "-2, 3, -6",
        "0, 5, 0",
        "1.5, 2, 3"
    })
    void multipliesNumbers(double first, double second, double expected) {
        assertEquals(expected, Calculator.multiply(first, second), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({
        "2, 3, 4, 24",
        "-2, 3, 4, -24",
        "0, 5, 6, 0",
        "1.5, 2, 3, 9"
    })
    void multipliesThreeNumbers(double first, double second, double third, double expected) {
        assertEquals(expected, Calculator.multiply(first, second, third), 1e-10);
    }

    @ParameterizedTest
    @CsvSource({
        "6, 3, 2",
        "-6, 3, -2",
        "0, 5, 0",
        "1, 4, 0.25"
    })
    void dividesNumbers(double first, double second, double expected) {
        assertEquals(expected, Calculator.divide(first, second), 1e-10);
    }

    @Test
    void divisionByZeroThrowsAnArithmeticException() {
        assertThrows(ArithmeticException.class, () -> Calculator.divide(1, 0));
    }
}
