package com.example.geminidemo.ai.tools;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorToolTest {

    private final CalculatorTool calculatorTool = new CalculatorTool();

    @Test
    void shouldEvaluateArithmeticExpression() {
        assertEquals("14", calculatorTool.calculate("2 + 3 * 4"));
        assertEquals("3.5", calculatorTool.calculate("(10 - 3) / 2"));
    }
}
