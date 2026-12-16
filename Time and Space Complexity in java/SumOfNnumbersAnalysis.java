// Sum Of N Numbers Analysis
/* 
// A. Iterative Approach

import java.util.*;

public class SumOfNnumbersAnalysis {

    public static void main(String[] args) {
        int n = 10;

        int sum = iterativeSum(n);
        System.out.println("Sum of first " + n + " numbers (Iterative): " + sum);
    }

    // Iterative sum
    // Time Complexity: O(n)
    // Space Complexity: O(1)
    public static int iterativeSum(int n) {
        int sum = 0; // constant space
        for (int i = 1; i <= n; i++) {
            sum += i; // n iterations
        }
        return sum;
    }
}
*/    

// B. Formula Approach (Optimized)

import java.util.*;

public class SumOfNnumbersAnalysis {

    public static void main(String[] args) {
        int n = 10;

        int sum = formulaSum(n);
        System.out.println("Sum of first " + n + " numbers (Formula): " + sum);
    }

    // Formula sum
    // Time Complexity: O(1)
    // Space Complexity: O(1)
    public static int formulaSum(int n) {
        return n * (n + 1) / 2;
    }
}
