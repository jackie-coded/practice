package recursion;

public class test {

    public static int fib(int num) {
        // Replace the next line with code that recursively calls fib
        if (num < 0) {
            throw new IllegalArgumentException("num must be >= 0");
        }
        if (num <= 2) {
            return num;
        }
        return fib(num - 1) + fib(num - 2) + fib(num - 3);
    }

    public static void main(String[] args) {
        System.out.println(fib(7));
    }

}
