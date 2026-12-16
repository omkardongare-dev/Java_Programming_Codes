// Nested Loop Analysis

import java.util.*;

public class NestedLoopAnalysis {

    public static void main(String[] args) {
        int n = 4;
        int m = 3;

        System.out.println("=== 1. Fixed n x n Nested Loop ===");
        fixedNestedLoop(n);

        System.out.println("\n=== 2. Outer n, Inner m Nested Loop ===");
        outerInnerDifferentSize(n, m);

        System.out.println("\n=== 3. Inner loop grows with outer loop ===");
        innerGrowsWithOuter(n);
    }

    // 1. Fixed n x n Nested Loop
    // Time Complexity: O(n^2)
    // Space Complexity: O(1)
    public static void fixedNestedLoop(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }

    // 2. Outer n, Inner m Nested Loop
    // Time Complexity: O(n*m)
    // Space Complexity: O(1)
    public static void outerInnerDifferentSize(int n, int m) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }

    // 3. Inner loop grows with outer loop
    // Time Complexity: O(n^2)
    // Space Complexity: O(1)
    public static void innerGrowsWithOuter(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.println("i=" + i + ", j=" + j);
            }
        }
    }
}
