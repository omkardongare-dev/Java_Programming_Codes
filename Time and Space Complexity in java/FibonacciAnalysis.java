// Fibonacci Analysis

import java.util.Arrays;

public class FibonacciAnalysis {

    public static void main(String[] args) {
        int n = 10;

        System.out.println("=== Recursive Fibonacci ===");
        // Time Complexity: O(2^n) - exponential
        // Space Complexity: O(n) - recursion stack depth
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacciRecursive(i) + " ");
        }
        System.out.println("\n");

        System.out.println("=== Iterative Fibonacci ===");
        // Time Complexity: O(n) - linear
        // Space Complexity: O(1) - only 3 variables used
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacciIterative(i) + " ");
        }
        System.out.println("\n");

        System.out.println("=== Recursive Fibonacci with Memoization ===");
        // Time Complexity: O(n) - each number calculated once
        // Space Complexity: O(n) - memo array + recursion stack
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacciMemo(i, memo) + " ");
        }
        System.out.println();
    }

    // Simple Recursive Fibonacci
    public static int fibonacciRecursive(int n) {
        if (n == 0) return 0;  // Base case
        if (n == 1) return 1;  // Base case
        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
    }

    // Iterative Fibonacci
    public static int fibonacciIterative(int n) {
        if (n == 0) return 0;  // Base case
        if (n == 1) return 1;  // Base case

        int a = 0, b = 1, c = 0;
        for (int i = 2; i <= n; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return c;
    }

    // Recursive Fibonacci with Memoization
    public static int fibonacciMemo(int n, int[] memo) {
        if (n == 0) return 0;  // Base case
        if (n == 1) return 1;  // Base case

        if (memo[n] != -1) return memo[n]; // Return cached value

        memo[n] = fibonacciMemo(n - 1, memo) + fibonacciMemo(n - 2, memo);
        return memo[n];
    }
}
