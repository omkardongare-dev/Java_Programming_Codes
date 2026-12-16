// 0/1 Knapsack Problem Using Tabulation (Bottom-Up DP in Java)

/*
Recurrence Relation:
dp[i][w] = max(
    value[i-1] + dp[i-1][w - weight[i-1]],  // pick item i
    dp[i-1][w]                              // don't pick item i
)
 */

import java.util.*;

public class KnapsackProblemUsingTabulation {

    public static int knapsack(int[] value, int[] weight, int n, int W) {
        int dp[][] = new int[n + 1][W + 1];

        // Build table dp[][] iteratively
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (weight[i - 1] <= w)
                    dp[i][w] = Math.max(
                            value[i - 1] + dp[i - 1][w - weight[i - 1]],
                            dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        return dp[n][W];
    }

    public static void main(String[] args) {
        int value[] = { 60, 100, 120 };
        int weight[] = { 10, 20, 30 };
        int W = 50;
        int n = value.length;

        System.out.println(knapsack(value, weight, n, W));
    }
}