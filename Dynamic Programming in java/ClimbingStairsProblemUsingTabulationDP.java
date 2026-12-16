// Climbing Stairs Problem Using Tabulation (DP – Bottom-Up)
// DP Relation
// dp[i] = dp[i-1] + dp[i-2] + dp[i-3]

import java.util.*;

public class ClimbingStairsProblemUsingTabulationDP {

    public static int countWays(int n) {
        if (n == 0)
            return 1;

        int dp[] = new int[n + 1];

        dp[0] = 1;
        if (n >= 1)
            dp[1] = 1;
        if (n >= 2)
            dp[2] = 2;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(countWays(n));
    }
}