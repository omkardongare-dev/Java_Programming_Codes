// Climbing Stairs Variation Problem
// count was to reach the nth stair. the person can climb either 1 stair, 2 stair or 3 stair at a time.
// Recursive Relation:
// ways(n) = ways(n - 1) + ways(n - 2) + ways(n - 3)

import java.util.*;

public class ClimbingStairsVariationProblem {

    public static int countWays(int n, int dp[]) {
        // Base cases
        if (n == 0)
            return 1;
        if (n < 0)
            return 0;

        // If already calculated
        if (dp[n] != 0)
            return dp[n];

        // Store result
        dp[n] = countWays(n - 1, dp)
                + countWays(n - 2, dp)
                + countWays(n - 3, dp);

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        int dp[] = new int[n + 1];
        System.out.println(countWays(n, dp));
    }
}