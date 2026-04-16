package org.example.ug9;

import java.util.Stack;

//This implementation supports the basic arithmetic operators (+, -, *, and /), as well as parentheses.
// It also respects the operator precedence and associativity rules.
// You can use the evaluate method to evaluate any infix expression passed as a string.
public class InfixCalculator {

    public static double evaluate(String expression) {
        char[] tokens = expression.toCharArray();

        // Stack for numbers
        Stack<Double> values = new Stack<>();

        // Stack for operators
        Stack<Character> operators = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {
            // Current token is a whitespace, skip it
            if (tokens[i] == ' ')
                continue;

            // Current token is a number, push it to the values stack
            if (Character.isDigit(tokens[i])) {
                StringBuilder sb = new StringBuilder();
                // There may be more than one digits in the number
                while (i < tokens.length && (Character.isDigit(tokens[i]) || tokens[i] == '.')) {
                    sb.append(tokens[i++]);
                }
                values.push(Double.parseDouble(sb.toString()));
                i--;
            } else if (tokens[i] == '(') {
                operators.push(tokens[i]);
            } else if (tokens[i] == ')') {
                while (operators.peek() != '(') {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.pop(); // Remove '('
            } else if (tokens[i] == '+' || tokens[i] == '-' || tokens[i] == '*' || tokens[i] == '/') {
                // While the top of 'operators' has same or greater precedence to current token,
                // which is an operator. Apply operator on top of 'operators' to top two elements in values stack
                while (!operators.isEmpty() && hasPrecedence(tokens[i], operators.peek())) {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                // Push current token to 'operators'
                operators.push(tokens[i]);
            }
        }

        // Entire expression has been parsed at this point,
        // apply remaining operators to remaining values
        while (!operators.isEmpty()) {
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
        }

        // Top of 'values' contains result, return it
        return values.pop();
    }

    private static boolean hasPrecedence(char op1, char op2) {
        if (op2 == '(' || op2 == ')')
            return false;
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-'))
            return false;
        return true;
    }

    private static double applyOperation(char op, double b, double a) {
        switch (op) {
            case '+':
                return a + b;
            case '-':
                return a - b;
            case '*':
                return a * b;
            case '/':
                if (b == 0)
                    throw new ArithmeticException("Cannot divide by zero");
                return a / b;
        }
        return 0;
    }

    public static void main(String[] args) {
        String expression = "3 + 4 * 2 / ( 1 - 5 ) ^ 2 ^ 3";
        System.out.println("Result: " + evaluate(expression));
    }
}

