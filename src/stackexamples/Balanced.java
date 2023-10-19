package stackexamples;

import java.util.Scanner;
import stack.*;

public class Balanced {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);
        System.out.println("Enter an expression");
        String expression = scnr.nextLine();
        if (isMatched(expression)) {
            System.out.println("Expression is balanced");
        } else {
            System.out.println("Expression is not balanced");
        }
        scnr.close();
    }

    public static boolean isMatched(String expression) {
        StackInterface<Character> buffer = new ArrayStack<>();
        try {
            for (char c : expression.toCharArray()) {
                switch (c) {
                    case '(':
                    case '[':
                    case '{':
                        buffer.push(c);
                        break;
                    case ')':
                        if (buffer.isEmpty()) {
                            return false;
                        }
                        if (buffer.pop() != '(') {
                            return false;
                        }
                        break;
                    case ']':
                        if (buffer.isEmpty()) {
                            return false;
                        }
                        if (buffer.pop() != '[') {
                            return false;
                        }
                        break;
                    case '}':
                        if (buffer.isEmpty()) {
                            return false;
                        }
                        if (buffer.pop() != '{') {
                            return false;
                        }
                        break;
                }
            }
        } catch (EmptyCollectionException e) {
            return false;
        }
        return buffer.isEmpty();
    }
}
