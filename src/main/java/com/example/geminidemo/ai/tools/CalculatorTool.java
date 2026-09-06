package com.example.geminidemo.ai.tools;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class CalculatorTool {

    private static final Logger log = LoggerFactory.getLogger(CalculatorTool.class);

    @Tool(description = "Evaluate a simple arithmetic expression such as 2 + 3 * 4 or (10 - 3) / 2.")
    public String calculate(@ToolParam(description = "The arithmetic expression to evaluate") String expression) {
        log.info("=== TOOL INVOKED: CalculatorTool === expression={}", expression);

        try {
            double result = evaluate(expression);
            String resultText = normalizeResult(result);
            log.info("=== TOOL RESULT: CalculatorTool === result={}", resultText);
            return resultText;
        }
        catch (IllegalArgumentException ex) {
            String errorMessage = "Invalid arithmetic expression: " + expression;
            log.error("=== TOOL ERROR: CalculatorTool === {}", errorMessage, ex);
            throw new IllegalArgumentException(errorMessage, ex);
        }
    }

    private double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        String sanitized = expression.replace(" ", "");
        if (sanitized.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }

        List<String> tokens = tokenize(sanitized);
        Deque<Double> values = new ArrayDeque<>();
        Deque<String> operators = new ArrayDeque<>();

        for (int i = 0; i < tokens.size(); i++) {
            String token = tokens.get(i);

            if (token.matches("[-+]?\\d+(\\.\\d+)?")) {
                values.push(Double.parseDouble(token));
                continue;
            }

            if (token.equals("(")) {
                operators.push(token);
                continue;
            }

            if (token.equals(")")) {
                while (!operators.isEmpty() && !operators.peek().equals("(")) {
                    applyOperator(values, operators.pop());
                }
                if (operators.isEmpty() || !operators.pop().equals("(")) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                continue;
            }

            if (isOperator(token)) {
                while (!operators.isEmpty() && !operators.peek().equals("(") && precedence(operators.peek()) >= precedence(token)) {
                    applyOperator(values, operators.pop());
                }
                operators.push(token);
                continue;
            }

            throw new IllegalArgumentException("Unsupported token: " + token);
        }

        while (!operators.isEmpty()) {
            if (operators.peek().equals("(")) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            applyOperator(values, operators.pop());
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return values.pop();
    }

    private List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);
            if (Character.isDigit(ch) || ch == '.') {
                current.append(ch);
                continue;
            }
            if (current.length() > 0) {
                tokens.add(current.toString());
                current.setLength(0);
            }
            if (isOperator(String.valueOf(ch)) || ch == '(' || ch == ')') {
                tokens.add(String.valueOf(ch));
            }
            else {
                throw new IllegalArgumentException("Unsupported character: " + ch);
            }
        }

        if (current.length() > 0) {
            tokens.add(current.toString());
        }

        return tokens;
    }

    private boolean isOperator(String token) {
        return "+".equals(token) || "-".equals(token) || "*".equals(token) || "/".equals(token);
    }

    private int precedence(String operator) {
        return switch (operator) {
            case "+", "-" -> 1;
            case "*", "/" -> 2;
            default -> 0;
        };
    }

    private void applyOperator(Deque<Double> values, String operator) {
        if (values.size() < 2) {
            throw new IllegalArgumentException("Invalid expression");
        }
        double right = values.pop();
        double left = values.pop();

        double result = switch (operator) {
            case "+" -> left + right;
            case "-" -> left - right;
            case "*" -> left * right;
            case "/" -> {
                if (right == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                yield left / right;
            }
            default -> throw new IllegalArgumentException("Unsupported operator: " + operator);
        };

        values.push(result);
    }

    private String normalizeResult(double result) {
        if (Math.rint(result) == result) {
            return Long.toString((long) result);
        }
        return Double.toString(result);
    }
}
