package revenge;

import queue.LinkedQueue;
import queue.QueueInterface;
import stack.LinkedStack;
import stack.StackInterface;
import tree.LinkedBinaryTree;

//use hashmap for the bonus question

//add scanner
import java.util.Scanner;

public class ExpressionTree extends LinkedBinaryTree<ExpressionToken> {
    Scanner scnr = new Scanner(System.in);

    public ExpressionTree(ExpressionToken element) {
        this(element, null, null);
    }

    public ExpressionTree(ExpressionToken element, ExpressionTree leftSubtree, ExpressionTree rightSubtree) {
        super();
        addRoot(element);
        attach(root, leftSubtree, rightSubtree);
    }

    public int evaluate() {
        return evaluateNode(root);
    }

    private int evaluateNode(Node<ExpressionToken> root) {
        int result, operand1, operand2;
        ExpressionToken element;

        element = root.getElement();

        if (element.isOperator()) {
            operand1 = evaluateNode(root.getLeft());
            operand2 = evaluateNode(root.getRight());
            result = computeTerm(element.getOperator(), operand1, operand2);
        } else if (element.isVariable()) {
            // ask user the value of the variable
            System.out.println("What is the value of " + element + "?");
            int varValue = scnr.nextInt();
            result = varValue;
        } else {
            result = element.getConstant();
        }

        return result;
    }

    private static int computeTerm(char operator, int operand1, int operand2) {
        int result = 0;

        switch (operator) {
            case '+':
                result = operand1 + operand2;
                break;
            case '-':
                result = operand1 - operand2;
                break;
            case '*':
                result = operand1 * operand2;
                break;
            case '/':
                result = operand1 / operand2;
                break;
        }

        return result;
    }

    // base case constant or variable
    // recursive case operator
    // incorporate paranthesis

    public String infix() {
        // You need to do something to how evaluate and evaluateNode work together.
        // Set up infix similar to evaluate and create a new infixNode method.

        // return "FIXME: replace with code to create infix expression";
        ;
        return "(" + infixNode(root) + ")";
    }

    // create infixNode method
    private String infixNode(Node<ExpressionToken> root) {
        String result = "", operand1, operand2;

        ExpressionToken element;

        element = root.getElement();

        // base case constant
        if (element.isConstant()) {
            return Integer.toString(element.getConstant());
        }

        // base case variable
        if (element.isVariable()) {
            return Integer.toString(element.getVariable());
        }

        // recursive case operator
        if (element.isOperator()) {
            operand1 = Integer.toString(evaluateNode(root.getLeft()));
            operand2 = Integer.toString(evaluateNode(root.getRight()));
            result = operand1 + " " + element.getOperator() + " " + operand2;
            return result;
        } else {
            // return result + infixNode(root);
            return infixNode(root);
        }
    }

    public String generateCode() {
        String code = "";

        String v = getVar();
        code = generateCodeNode(root, v) + "Result in " + v;
        putVar(v);

        return code;
    }

    private String generateCodeNode(Node<ExpressionToken> root, String v) {
        String code, operand1Code, operand2Code;
        ExpressionToken element;

        element = root.getElement();

        if (element.isOperator()) {
            operand1Code = generateCodeNode(root.getLeft(), v);
            String vr = getVar();
            operand2Code = generateCodeNode(root.getRight(), vr);
            code = operand1Code +
                    operand2Code +
                    "    " + getOperation(element.getOperator()) + " " +
                    v + ", " + v + ", " + vr + "\n";
            putVar(vr);
        } else {
            code = "    li  " + v + ", " + element.getConstant() + "\n";
        }

        return code;
    }

    private static String getOperation(char operator) {
        String result = "???";

        switch (operator) {
            case '+':
                result = "add";
                break;
            case '-':
                result = "sub";
                break;
            case '*':
                result = "mul";
                break;
            case '/':
                result = "div";
                break;
        }

        return result;
    }

    private static StackInterface<String> vars;

    static {
        vars = new LinkedStack<String>();
        vars.push("$v1");
        vars.push("$v0");
        vars.push("$a3");
        vars.push("$a2");
        vars.push("$a1");
        vars.push("$a0");
        vars.push("$s7");
        vars.push("$s6");
        vars.push("$s5");
        vars.push("$s4");
        vars.push("$s3");
        vars.push("$s2");
        vars.push("$s1");
        vars.push("$s0");
        vars.push("$t9");
        vars.push("$t8");
        vars.push("$t7");
        vars.push("$t6");
        vars.push("$t5");
        vars.push("$t4");
        vars.push("$t3");
        vars.push("$t2");
        vars.push("$t1");
        vars.push("$t0");
    }

    private static String getVar() {
        return vars.pop();
    }

    private static void putVar(String v) {
        vars.push(v);
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        QueueInterface<Node<ExpressionToken>> nodes = new LinkedQueue<>();
        Node<ExpressionToken> current;
        int printDepth = this.height(root);
        int possibleNodes = (int) Math.pow(2, printDepth + 1) - 1;
        int currentLevel = 0;
        int previousLevel = -1;
        double log2 = Math.log(2);

        nodes.enqueue(root);

        for (int countNodes = 1; countNodes <= possibleNodes; countNodes++) {
            current = nodes.dequeue();
            currentLevel = (int) (Math.log(countNodes) / log2);
            if (currentLevel > previousLevel) {
                if (currentLevel > 0) {
                    result.append("\n");
                }
                previousLevel = currentLevel;
                appendSpaces(result, Math.pow(2, printDepth - currentLevel) - 1);
            } else {
                appendSpaces(result, Math.pow(2, printDepth - currentLevel + 1) - 1);
            }
            if (current != null) {
                result.append(current.getElement());
                nodes.enqueue(current.getLeft());
                nodes.enqueue(current.getRight());
            } else {
                appendSpaces(result, 1);
                nodes.enqueue(null);
                nodes.enqueue(null);
            }
        }

        return result.toString();
    }

    private static void appendSpaces(StringBuilder sb, double spaces) {
        for (int i = 0; i < spaces; i++) {
            sb.append(" ");
        }
    }
}
