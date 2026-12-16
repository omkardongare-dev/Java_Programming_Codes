// Min Absolute Difference pairs
// given two arrays A and B of equal length n. pair each elament of array A to an element in array B, such that sum S of absolute differences of all the pairs is minimum.
// A=[4,1,8,7]  B=[2,3,6,5]

import java.util.*;

public class MinAbsoluteDifferencePairsProblem {

    public static void main(String[] args) {
        int A[] = {4, 1, 8, 7};
        int B[] = {2, 3, 6, 5};
        int n = A.length;

        // Manual sort for A
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (A[i] > A[j]) {
                    int temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                }
            }
        }

        // Manual sort for B
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (B[i] > B[j]) {
                    int temp = B[i];
                    B[i] = B[j];
                    B[j] = temp;
                }
            }
        }

        // Pair elements in order and calculate sum of absolute differences
        int sum = 0;
        System.out.print("Pairs: ");
        for (int i = 0; i < n; i++) {
            System.out.print("(" + A[i] + "," + B[i] + ") ");
            sum += Math.abs(A[i] - B[i]);
        }

        System.out.println("\nMinimum sum of absolute differences = " + sum);
    }
}
