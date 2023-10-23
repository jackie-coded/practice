package postfix;

import java.util.Scanner;
import stack.*;
import java.lang.Math;

public class PostfixEvaluator {
    private final static String ADD = "+";
    private final static String SUBTRACT = "-";
    private final static String MULTIPLY = "*";
    private final static String DIVIDE = "/";
    // TODO: Add constants here for the other operators
    private final static String MODULO = "%";
    private final static String POWER = "^";
    private final static String UNARY = "~";

    public double evaluate(String expr) throws InvalidTokenException {
        StackInterface<Double> stack = new ArrayStack<>();
        Scanner parser = new Scanner(expr);
        String token;
        double op1;
        double op2;
        double op3;
        double result;

        while (parser.hasNext()) {
            if (parser.hasNextDouble()) {
                result = parser.nextDouble();
                stack.push(result);
            } else {
                token = parser.next();
                if (isBinaryOperator(token)) {
                    op2 = stack.pop();
                    op1 = stack.pop();
                    result = evaluateBinaryOperator(token, op1, op2);
                    stack.push(result);
                } else if (isUnaryOperator(token)) {
                    // TODO: Add code here similar to the code above but adjusted for unary
                    // operators

                } else if (isTernaryOperator(token)) {
                    // TODO: Add code here similar to the code above but adjusted for the ternary
                    // operator

                } else {
                    throw new InvalidTokenException(("Invalid token: " + token));
                }
            }
        }

        // TODO: Add some logic here to detect if there were too many operands and throw
        // TooManyOperandsException

        return (stack.pop());
    }

    private boolean isBinaryOperator(String token) {
        // TODO: Expand this logic to recognize more binary operators
        return (token.equals(ADD) ||
                token.equals(SUBTRACT) ||
                token.equals(MULTIPLY) ||
                token.equals(DIVIDE) ||
                token.equals(MODULO) ||
                token.equals(POWER));
    }

    private boolean isUnaryOperator(String token) {
        // TODO: Change the return false to code that returns the result for unary
        // operators
        return false;
    }

    private boolean isTernaryOperator(String token) {
        // TODO: Change the return false to code that returns the result for the ternary
        // operator
        return false;
    }

    private double evaluateBinaryOperator(String operation, double op1, double op2) {
        // TODO: Expand this logic to handle more binary operators
        double result = 0;

        switch (operation) {
            case ADD:
                result = op1 + op2;
                break;

            case SUBTRACT:
                result = op1 - op2;
                break;

            case MULTIPLY:
                result = op1 * op2;
                break;

            case DIVIDE:
                result = op1 / op2;
                break;
            case MODULO:
                result = op1 % op2;
            case POWER:
                result = Math.pow(op1, op2);
        }

        return result;
    }

    private double evaluateUnaryOperator(String operation, double op1) {
        // TODO: Replace return 0 with code similar to evaluateBinaryOperator
        return 0;
    }

    private double evaluateTernaryOperator(String operation, double op1, double op2, double op3) {
        // TODO: Replace return 0 with code similar to evaluateBinaryOperator
        return 0;
    }
}
