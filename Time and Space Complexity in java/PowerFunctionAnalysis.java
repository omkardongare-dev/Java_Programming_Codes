// Power Function Analysis

import java.util.*;

public class PowerFunctionAnalysis {

    public static void main(String[] args) {
        int x = 2;
        int n = 10;

        System.out.println("Power Function Analysis:");

        // Iterative
        System.out.println("Iterative: " + x + "^" + n + " = " + powerIterative(x, n));
        // Time Complexity: O(n), Space Complexity: O(1)

        // Simple Recursive
        System.out.println("Recursive: " + x + "^" + n + " = " + powerRecursive(x, n));
        // Time Complexity: O(n), Space Complexity: O(n)

        // Optimized Recursive (Fast Exponentiation)
        System.out.println("Fast Recursive: " + x + "^" + n + " = " + powerFast(x, n));
        // Time Complexity: O(log n), Space Complexity: O(log n)
    }

    // Iterative Method
    public static long powerIterative(int x, int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result *= x;
        }
        return result;
    }

    // Simple Recursive Method
    public static long powerRecursive(int x, int n) {
        if (n == 0) return 1;
        return x * powerRecursive(x, n - 1);
    }

    // Optimized Recursive (Fast Exponentiation)
    public static long powerFast(int x, int n) {
        if (n == 0) return 1;

        long half = powerFast(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        } else {
            return half * half * x;
        }
    }
}
