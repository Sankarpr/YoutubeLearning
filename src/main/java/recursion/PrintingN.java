package recursion;

public class PrintingN {
    public static void main(String[] args) {
        int n = 0; // Example value for n
        printN(n);
    }

    public static void printN(int n) {
        if (n == 5) {
            return; // Base case: if n is 0, do nothing
        }
        System.out.println(n); // Print the current value of n
        printN(n + 1); // Recursive call with n decremented by 1
    }
}
