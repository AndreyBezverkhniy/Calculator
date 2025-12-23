package org.skypro.calculator.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.skypro.calculator.exception.ZeroDivisorException;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceImplTest {
    CalculatorService calculatorService = new CalculatorServiceImpl();

    @Test
    public void plusWhen1plus2ThenReturns3() {
        String actual = calculatorService.plus(1, 2);
        assertEquals(actual, "1 + 2 = 3");
    }

    @Test
    public void plusWhen3plus4ThenReturns7() {
        String actual = calculatorService.plus(3, 4);
        assertEquals(actual, "3 + 4 = 7");
    }

    @Test
    public void minusWhen1minus2ThenReturnsminus1() {
        String actual = calculatorService.minus(1, 2);
        assertEquals(actual, "1 - 2 = -1");
    }

    @Test
    public void minusWhen4minus3ThenReturns1() {
        String actual = calculatorService.minus(4, 3);
        assertEquals(actual, "4 - 3 = 1");
    }

    @Test
    public void multiplyWhen2multiply3ThenReturns6() {
        String actual = calculatorService.multiply(2, 3);
        assertEquals(actual, "2 * 3 = 6");
    }

    @Test
    public void multiplyWhen4multiply5ThenReturns20() {
        String actual = calculatorService.multiply(4, 5);
        assertEquals(actual, "4 * 5 = 20");
    }

    @Test
    public void divideWhen15divide4ThenReturns3() {
        String actual = calculatorService.divide(15, 4);
        assertEquals(actual, "15 / 4 = 3");
    }

    @Test
    public void divideWhen25divide5ThenReturns5() {
        String actual = calculatorService.divide(25, 5);
        assertEquals(actual, "25 / 5 = 5");
    }

    @Test
    public void divideWhen1divide0ThenThrowsZeroDivisorException() {
        assertThrows(ZeroDivisorException.class,
                () -> calculatorService.divide(1, 0));
    }

    public static Stream<Arguments> plusTestSourse() {
        return Stream.of(
                Arguments.of(1, 2, "1 + 2 = 3"),
                Arguments.of(3, 4, "3 + 4 = 7")
        );
    }

    @ParameterizedTest
    @MethodSource("plusTestSourse")
    public void plusTest(Integer num1, Integer num2, String result) {
        String actual = calculatorService.plus(num1, num2);
        assertEquals(actual, result);
    }

    public static Stream<Arguments> minusTestSourse() {
        return Stream.of(
                Arguments.of(1, 2, "1 - 2 = -1"),
                Arguments.of(4, 3, "4 - 3 = 1")
        );
    }

    @ParameterizedTest
    @MethodSource("minusTestSourse")
    public void minusTest(Integer num1, Integer num2, String result) {
        String actual = calculatorService.minus(num1, num2);
        assertEquals(actual, result);
    }

    public static Stream<Arguments> multiplyTestSourse() {
        return Stream.of(
                Arguments.of(2, 3, "2 * 3 = 6"),
                Arguments.of(4, 5, "4 * 5 = 20")
        );
    }

    @ParameterizedTest
    @MethodSource("multiplyTestSourse")
    public void multiplyTest(Integer num1, Integer num2, String result) {
        String actual = calculatorService.multiply(num1, num2);
        assertEquals(actual, result);
    }

    public static Stream<Arguments> divideTestSourse() {
        return Stream.of(
                Arguments.of(15, 4, "15 / 4 = 3"),
                Arguments.of(25, 5, "25 / 5 = 5")
        );
    }

    @ParameterizedTest
    @MethodSource("divideTestSourse")
    public void divideTest(Integer num1, Integer num2, String result) {
        String actual = calculatorService.divide(num1, num2);
        assertEquals(actual, result);
    }
}