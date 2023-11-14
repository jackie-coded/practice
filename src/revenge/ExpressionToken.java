package revenge;

public class ExpressionToken {
    private enum TokenType {
        CONSTANT, OPERATOR
    };

    private TokenType type;
    private int constant;
    private char operator;

    // Note how the constructor is private. This means that users of this class are
    // not allowed to use new ExpressionToken() directly. Instead, they must use one
    // of the specialized static methods to create an operator, constant, or
    // variable (you have to add support for variables).
    // You may not change this constructor. You must add your support for variables
    // by creating a public static method and using this constructor from it.
    private ExpressionToken(TokenType type) {
        this.type = type;
    }

    public static ExpressionToken createConstant(int constant) {
        ExpressionToken et = new ExpressionToken(TokenType.CONSTANT);
        et.constant = constant;
        return et;
    }

    public static ExpressionToken createOperator(char operator) {
        ExpressionToken et = new ExpressionToken(TokenType.OPERATOR);
        et.operator = operator;
        return et;
    }

    public boolean isConstant() {
        return (type == TokenType.CONSTANT);
    }

    public boolean isOperator() {
        return (type == TokenType.OPERATOR);
    }

    public int getConstant() {
        return constant;
    }

    public char getOperator() {
        return operator;
    }

    public String toString() {
        // The use of "" + is an easy, generic way to force char and int to String.
        if (isOperator()) {
            return "" + operator;
        } else {
            return "" + constant;
        }
    }
}
