// Climbing Stars Problem Using Memoization DP
// count was to reach the nth stair. the person can climb either 1 stair or 2 stair at a time.

// Idea
// We use recursion + DP array to store already computed results so the same subproblem is not solved again.
// Recurrence Relation:   ways(n) = ways(n - 1) + ways(n - 2)

import java.util.*;

public class ClimbingStairsProblemUsingMemoizationDP {

    public static int countWays(int n, int dp[]) {  // O(n)
        // Base cases
        if (n == 0)
            return 1;
        if (n < 0)
            return 0;

        // If already calculated
        if (dp[n] != 0)
            return dp[n];

        // Store and return result
        dp[n] = countWays(n - 1, dp) + countWays(n - 2, dp);
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int dp[] = new int[n + 1];
        System.out.println(countWays(n, dp));
    }
}
