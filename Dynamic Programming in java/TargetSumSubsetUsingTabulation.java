// Target Sum Subset Problem Using Tabulation (DP – Bottom-Up)
/*
Recurrence Relation:
dp[i][j] = dp[i-1][j] || dp[i-1][j - arr[i-1]]   (if j >= arr[i-1])
- dp[i-1][j] → don’t include current element
- dp[i-1][j - arr[i-1]] → include current element 
*/

import java.util.*;

public class TargetSumSubsetUsingTabulation {

    public static boolean isSubsetSum(int[] arr, int n, int sum) {
        boolean dp[][] = new boolean[n + 1][sum + 1];

        // Initialize
        for (int i = 0; i <= n; i++)
            dp[i][0] = true; // sum 0 is always possible (empty subset)

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                if (arr[i - 1] <= j)
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - arr[i - 1]];
                else
                    dp[i][j] = dp[i - 1][j];
            }
        }

        return dp[n][sum];
    }

    public static void main(String[] args) {
        int arr[] = { 2, 3, 7, 8, 10 };
        int sum = 11;
        int n = arr.length;

        if (isSubsetSum(arr, n, sum))
            System.out.println("Subset with target sum exists");
        else
            System.out.println("Subset with target sum does NOT exist");
    }
}
