package org.skypro.calculator.service;

import org.skypro.calculator.exception.IncorrectRequestParamsException;
import org.skypro.calculator.exception.ZeroDivisorException;
import org.springframework.stereotype.Service;

@Service
public class CalculatorServiceImpl implements CalculatorService {
    void validateIntegers(Integer num1, Integer num2) {
        if (num1 == null || num2 == null) {
            throw new IncorrectRequestParamsException();
        }
    }

    private String generateMessage(Integer num1, Integer num2, String operation, Integer result) {
        return num1.toString() + " " + operation + " " + num2 + " = " + result;
    }

    @Override
    public String plus(Integer num1, Integer num2) {
        validateIntegers(num1, num2);
        return generateMessage(num1, num2, "+", num1 + num2);
    }

    @Override
    public String minus(Integer num1, Integer num2) {
        validateIntegers(num1, num2);
        return generateMessage(num1, num2, "-", num1 - num2);
    }

    @Override
    public String multiply(Integer num1, Integer num2) {
        validateIntegers(num1, num2);
        return generateMessage(num1, num2, "*", num1 * num2);
    }

    @Override
    public String divide(Integer num1, Integer num2) {
        validateIntegers(num1, num2);
        if (num2 == 0) {
            throw new ZeroDivisorException();
        }
        return generateMessage(num1, num2, "/", num1 / num2);
    }
}
