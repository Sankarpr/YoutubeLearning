package recursion;

public class Factorial {
    public static void main(String[] args) {
        int n = 4; // Example value for n
        int result = factorial(n);
        System.out.println("Factorial of " + n + " is: " + result);
    }

    private static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // Base case: factorial of 0 or 1 is 1
        }
        return n * factorial(n - 1); // Recursive case: n * factorial of (n-1)
    }
}
