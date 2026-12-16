// Simple Loop Analysis 

import java.util.*;

public class SimpleLoopAnalysis {

    public static void main(String[] args) {
        int n = 5; // Example input size

        System.out.println("=== Single Loop (O(n)) ===");
        singleLoop(n);

        System.out.println("\n=== Nested Loop (O(n^2)) ===");
        nestedLoop(n);

        System.out.println("\n=== Loop with Half Iterations (O(n)) ===");
        halfLoop(n);
    }

    // Single loop - linear time, constant space
    public static void singleLoop(int n) {
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        for (int i = 0; i < n; i++) {
            System.out.println("Single Loop i: " + i);
        }
    }

    // Nested loop - quadratic time, constant space
    public static void nestedLoop(int n) {
        // Time Complexity: O(n^2)
        // Space Complexity: O(1)
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("Nested Loop i,j: " + i + "," + j);
            }
        }
    }

    // Loop with half iterations - still linear time, constant space
    public static void halfLoop(int n) {
        // Time Complexity: O(n)
        // Space Complexity: O(1)
        for (int i = 0; i < n; i += 2) {
            System.out.println("Half Loop i: " + i);
        }
    }
}
