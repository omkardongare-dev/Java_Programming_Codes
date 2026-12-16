// Matrix Chain Multiplication (MCM)
// Using Memoization (Top-Down Dynamic Programming)

import java.util.Arrays;

public class MatrixChainMultiplicationUsingMemoization {

    static int[][] dp;

    // Memoized recursive function
    public static int mcm(int[] arr, int i, int j) {

        // Base case
        if (i == j) {
            return 0;
        }

        // If already computed
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int minCost = Integer.MAX_VALUE;

        // Try all possible partitions
        for (int k = i; k < j; k++) {

            int cost = mcm(arr, i, k)
                     + mcm(arr, k + 1, j)
                     + arr[i - 1] * arr[k] * arr[j];

            minCost = Math.min(minCost, cost);
        }

        dp[i][j] = minCost; // Store result
        return dp[i][j];
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 3};

        int n = arr.length;

        // Initialize DP table
        dp = new int[n][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        int result = mcm(arr, 1, n - 1);

        System.out.println("Minimum number of multiplications = " + result);
    }
}
