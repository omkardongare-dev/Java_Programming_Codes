// Recursive Complexity Analysis

import java.util.*;

public class RecursiveComplexityAnalysis {

    public static void main(String[] args) {
        int n = 10; // Fibonacci sequence up to n

        System.out.println("Fibonacci Sequence (Recursive) up to n = " + n + ":");
        for (int i = 0; i < n; i++) {
            System.out.print(fibonacci(i) + " ");
        }
    }

    /**
     * Recursive Fibonacci function
     * Time Complexity: O(2^n) - exponential
     * Space Complexity: O(n) - recursion stack depth
     */
    public static int fibonacci(int n) {
        if (n == 0) return 0;   // Base case 1
        if (n == 1) return 1;   // Base case 2
        return fibonacci(n - 1) + fibonacci(n - 2); // Recursive calls
    }
}
