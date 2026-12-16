// 0/1 Knapsack Problem Using Memoization (Top-Down DP in Java)

/*
Recurrence Relation:
knapsack(i, W) = max(
    value[i-1] + knapsack(i-1, W - weight[i-1]),  // pick
    knapsack(i-1, W)                              // not pick
)
 */

import java.util.*;

public class KnapsackProblemUsingMemoization {

    // Recursive function with memoization
    public static int knapsack(int[] value, int[] weight, int n, int W, int dp[][]) {
        // Base case
        if (n == 0 || W == 0)
            return 0;

        // If already calculated
        if (dp[n][W] != -1)
            return dp[n][W];

        if (weight[n - 1] <= W) {
            // Pick or not pick
            int pick = value[n - 1] + knapsack(value, weight, n - 1, W - weight[n - 1], dp);
            int notPick = knapsack(value, weight, n - 1, W, dp);
            dp[n][W] = Math.max(pick, notPick);
        } else {
            // Can't pick, only not pick
            dp[n][W] = knapsack(value, weight, n - 1, W, dp);
        }

        return dp[n][W];
    }

    public static void main(String[] args) {
        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int W = 50;
        int n = value.length;

        // Initialize dp array with -1
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= W; j++) {
                dp[i][j] = -1;
            }
        }

        System.out.println(knapsack(value, weight, n, W, dp));
    }
}
