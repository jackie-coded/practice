package recursion;

import linkedlist.SinglyLinkedList;

public class RecursiveMethods {
    // Return sum of numbers from 1 to num
    // May assume num >= 0
    // What happens if this method is called with a number < 0 ?
    public static int sum(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("num must be >= 0");
        }
        if (num == 0) {
            return 0;
        } else {
            return num + sum(num - 1);
        }
    }

    // Return the product of numbers from 1 to num
    // May assume num >= 1
    public static int factorial(int num) {
        // Replace the next line with code that recursively calls factorial
        if (num < 1) {
            throw new IllegalArgumentException("num must be >= 1");
        }
        if (num == 1) {
            return 1;
        }
        return num * factorial(num - 1);
    }

    // Implement integer exponents raising base to the power of exp
    // May assume exp >= 0
    public static int power(int base, int exp) {
        // Replace the next line with code that recursively calls power (don't use
        // Math.pow)
        if (exp < 0) {
            throw new IllegalArgumentException("exp must be >= 0");
        }
        if (exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    // Implement Fibonacci sequence
    // fib(0) = 0
    // fib(1) = 1
    // fib(num) = fib(num - 1) + fib(num - 2)
    // May assume num >= 0
    public static int fib(int num) {
        // Replace the next line with code that recursively calls fib
        if (num < 0) {
            throw new IllegalArgumentException("num must be >= 0");
        }
        if (num == 0) {
            return 0;
        }
        if (num == 1) {
            return 1;
        }
        return fib(num - 1) + fib(num - 2);
    }

    // Implement Euclidean Greatest Common Divisor (GCD)
    // x, if y is 0
    // gcd(y, x % y), otherwise
    public static int gcd(int x, int y) {
        // Replace the next line with code that recursively calls gcd
        if (y == 0) {
            return x;
        }
        return gcd(y, x % y);
    }

    // Add logic to use recursion to reverse the provided list. You are not allowed
    // to create a new linked list or use an array or any other type of collection.
    // For the list variable, you may call any of its methods, but you may only call
    // each a single time from inside this method. Your logic must be coded so it
    // can reverse a list of any size.
    public static void reverseList(SinglyLinkedList<Integer> list) {
        if (list.isEmpty()) {
            return;
        } else {
            Integer n = list.removeFirst();
            reverseList(list);
            list.addLast(n);
            return;
        }
    }

    static int testRun = 0;
    static int testPassed = 0;
    static int testFailed = 0;

    public static void otest(String description, Object computedValue, Object correctValue) {
        String prefix;
        String suffix;

        testRun++;

        if (computedValue.equals(correctValue)) {
            testPassed++;
            prefix = "+";
            suffix = "";
        } else {
            testFailed++;
            prefix = "-";
            suffix = ", expected " + correctValue;
        }

        System.out.println(prefix + " " + description + " returned " + computedValue + suffix);
    }

    public static void itest(String description, Integer computedValue, Integer correctValue) {
        otest(description, computedValue, correctValue);
    }

    public static void main(String[] args) {
        itest("sum(5)", sum(5), 15);
        itest("factorial(5)", factorial(5), 120);
        itest("power(10, 0)", power(10, 0), 1);
        itest("power(2, 3)", power(2, 3), 8);
        itest("power(3, 2)", power(3, 2), 9);
        itest("power(10, 4)", power(10, 4), 10000);
        itest("fib(0)", fib(0), 0);
        itest("fib(1)", fib(1), 1);
        itest("fib(2)", fib(2), 1);
        itest("fib(3)", fib(3), 2);
        itest("fib(4)", fib(4), 3);
        itest("fib(5)", fib(5), 5);
        itest("gcd(3, 6)", gcd(3, 6), 3);
        itest("gcd(8, 60)", gcd(8, 60), 4);

        SinglyLinkedList<Integer> nums = new SinglyLinkedList<>();
        nums.addLast(1);
        nums.addLast(5);
        nums.addLast(12);
        nums.addLast(17);
        reverseList(nums);
        otest("reversed", nums.toString(), "[ 17, 12, 5, 1 ]");

        System.out.println();
        System.out.println(
                "For " + testRun + " tests, " +
                        testPassed + " passed and " +
                        testFailed + " failed");
    }
}
