// Longest Common Subsequence Using Memoization
// Given two strings, find the length of the longest subsequence common to both strings using recursion + memoization.

import java.util.Arrays;

public class LongestCommonSubsequenceUsingMemoization {

    static int[][] dp;

    public static int lcs(String s1, String s2, int m, int n) {

        // Base case
        if (m == 0 || n == 0)
            return 0;

        // If already computed
        if (dp[m][n] != -1)
            return dp[m][n];

        // If characters match
        if (s1.charAt(m - 1) == s2.charAt(n - 1)) {
            dp[m][n] = 1 + lcs(s1, s2, m - 1, n - 1);
        } 
        // If characters do not match
        else {
            dp[m][n] = Math.max(
                    lcs(s1, s2, m - 1, n),
                    lcs(s1, s2, m, n - 1)
            );
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        String s1 = "ABCBDAB";
        String s2 = "BDCAB";

        int m = s1.length();
        int n = s2.length();

        dp = new int[m + 1][n + 1];

        // Initialize dp table with -1
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        System.out.println("Length of LCS = " +
                lcs(s1, s2, m, n));
    }
}
