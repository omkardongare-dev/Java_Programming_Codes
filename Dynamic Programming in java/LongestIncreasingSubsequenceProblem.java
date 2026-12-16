// Longest Increasing Subsequence (LIS) Problem
// Given an array of integers, find the length of the longest subsequence such that:
// - The elements are in increasing order
// - The subsequence is not necessarily contiguous

import java.util.Arrays;

public class LongestIncreasingSubsequenceProblem {

    public static int lis(int[] arr) {

        int n = arr.length;
        int[] dp = new int[n];

        // Every element is LIS of length 1
        Arrays.fill(dp, 1);

        // Build LIS DP array
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {

                if (arr[j] < arr[i]) {
                    dp[i] = Math.max(dp[i], dp[j] + 1);
                }
            }
        }

        // Find maximum value in dp[]
        int maxLIS = 0;
        for (int val : dp) {
            maxLIS = Math.max(maxLIS, val);
        }

        return maxLIS;
    }

    public static void main(String[] args) {

        int[] arr = {10, 9, 2, 5, 3, 7, 101, 18};

        System.out.println("Length of LIS = " + lis(arr));
    }
}
