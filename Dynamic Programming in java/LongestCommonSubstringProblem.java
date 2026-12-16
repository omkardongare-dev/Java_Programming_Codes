// Longest Common Substring Problem
// Given two strings, find the length of the longest substring that appears contiguously in both strings.

public class LongestCommonSubstringProblem {

    public static int longestCommonSubstring(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp = new int[m + 1][n + 1];
        int maxLength = 0;

        // Build DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                    maxLength = Math.max(maxLength, dp[i][j]);
                } else {
                    dp[i][j] = 0;
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        String s1 = "ABABC";
        String s2 = "BABCA";

        System.out.println("Length of Longest Common Substring = " +
                longestCommonSubstring(s1, s2));
    }
}
