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
    private final static String FACTORIAL = "!";
    private final static String ABSVALUE = "@";
    private final static String GREATERTHAN = ">";
    private final static String LESSTHAN = "<";
    private final static String EQUALTO = "=";
    private final static String AND = "&";
    private final static String OR = "|";
    private final static String CONDITIONAL = "?";

    public double evaluate(String expr) throws InvalidTokenException, TooManyOperandsException {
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
                    op1 = stack.pop();
                    result = evaluateUnaryOperator(token, op1);
                    stack.push(result);
                } else if (isTernaryOperator(token)) {
                    // TODO: Add code here similar to the code above but adjusted for the ternary
                    // operator
                    op3 = stack.pop();
                    op2 = stack.pop();
                    op1 = stack.pop();
                    result = evaluateTernaryOperator(token, op1, op2, op3);
                    stack.push(result);
                } else {
                    throw new InvalidTokenException(("Invalid token: " + token));
                }
            }
        }

        // TODO: Add some logic here to detect if there were too many operands and throw
        // TooManyOperandsException
        if (stack.size() > 1) {
            throw new EmptyCollectionException("Too few operands.");
        }
        return (stack.pop());
    }

    private boolean isBinaryOperator(String token) {
        // TODO: Expand this logic to recognize more binary operators
        return (token.equals(ADD) ||
                token.equals(SUBTRACT) ||
                token.equals(MULTIPLY) ||
                token.equals(DIVIDE) ||
                token.equals(MODULO) ||
                token.equals(POWER) ||
                token.equals(GREATERTHAN) ||
                token.equals(LESSTHAN) ||
                token.equals(EQUALTO) ||
                token.equals(AND) ||
                token.equals(OR));
    }

    private boolean isUnaryOperator(String token) {
        // TODO: Change the return false to code that returns the result for unary
        // operators
        return (token.equals(UNARY) ||
                token.equals(FACTORIAL) ||
                token.equals(ABSVALUE));
    }

    private boolean isTernaryOperator(String token) {
        // TODO: Change the return false to code that returns the result for the ternary
        // operator
        return token.equals(CONDITIONAL);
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
                break;

            case POWER:
                result = Math.pow(op1, op2);
                break;

            case GREATERTHAN:
                if (op1 > op2) {
                    result = 1;
                } else {
                    result = 0;
                }
                break;

            case LESSTHAN:
                if (op1 < op2) {
                    result = 1;
                } else {
                    result = 0;
                }
                break;

            case EQUALTO:
                if (Double.compare(op1, op2) == 0) {
                    result = 1;
                } else {
                    result = 0;
                }
                break;

            case AND:
                if (Double.compare(op1, op2) == 0) {
                    result = 1;
                } else {
                    result = 0;
                }
                break;

            case OR:
                if (Double.compare(op1, op2) != 0) {
                    result = 1;
                } else {
                    result = 0;
                }
                break;
        }
        return result;
    }

    private double evaluateUnaryOperator(String operation, double op1) {
        // TODO: Replace return 0 with code similar to evaluateBinaryOperator
        double result = 0;

        switch (operation) {
            case UNARY:
                result = -op1;
                break;

            case FACTORIAL:
                result = factorial(op1);
                break;

            case ABSVALUE:
                result = Math.abs(op1);
                break;
        }
        return result;
    }

    private double evaluateTernaryOperator(String operation, double op1, double op2, double op3) {
        // TODO: Replace return 0 with code similar to evaluateBinaryOperator
        double result = 0;
        if (op1 != 0) {
            result = op2;
        } else {
            result = op3;
        }
        return result;
    }

    private static double factorial(double num) {
        // Replace the next line with code that recursively calls factorial
        if (num < 1) {
            throw new IllegalArgumentException("num must be >= 1");
        }
        if (num == 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }
}
