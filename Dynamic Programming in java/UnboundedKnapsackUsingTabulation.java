// Unbounded Knapsack Problem Using Tabulation (Bottom-Up DP in Java)
/*
Recurrence Relation:
dp[i][w] = max(
    dp[i-1][w],                        // don't pick item i
    value[i-1] + dp[i][w - weight[i-1]] // pick item i (can pick again)
) 
*/

import java.util.*;

public class UnboundedKnapsackUsingTabulation {

    public static int unboundedKnapsack(int[] value, int[] weight, int n, int W) {
        int dp[][] = new int[n + 1][W + 1];

        // Build table dp[][] iteratively
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (weight[i - 1] <= w)
                    dp[i][w] = Math.max(
                            dp[i - 1][w], // don't pick
                            value[i - 1] + dp[i][w - weight[i - 1]] // pick (unbounded)
                    );
                else
                    dp[i][w] = dp[i - 1][w]; // can't pick
            }
        }

        return dp[n][W];
    }

    public static void main(String[] args) {
        int value[] = { 10, 30, 20 };
        int weight[] = { 5, 10, 15 };
        int W = 100;
        int n = value.length;

        System.out.println(unboundedKnapsack(value, weight, n, W));
    }
}