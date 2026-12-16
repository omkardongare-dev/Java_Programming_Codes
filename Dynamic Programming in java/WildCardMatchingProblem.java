// Wildcard Matching Problem
// a text string s
// a pattern string p that may contain wildcards
// Check whether the entire string matches the pattern.
// Wildcards:
// ? → matches any single character
// * → matches any sequence of characters (including empty sequence)

public class WildCardMatchingProblem {

    public static boolean isMatch(String s, String p) {

        int m = s.length();
        int n = p.length();

        boolean[][] dp = new boolean[m + 1][n + 1];

        // Base case
        dp[0][0] = true;

        // Pattern matches empty string
        for (int j = 1; j <= n; j++) {
            if (p.charAt(j - 1) == '*') {
                dp[0][j] = dp[0][j - 1];
            }
        }

        // Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                char pc = p.charAt(j - 1);
                char sc = s.charAt(i - 1);

                if (pc == sc || pc == '?') {
                    dp[i][j] = dp[i - 1][j - 1];
                } 
                else if (pc == '*') {
                    dp[i][j] = dp[i][j - 1] || dp[i - 1][j];
                } 
                else {
                    dp[i][j] = false;
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        String s = "adceb";
        String p = "*a*b";

        System.out.println("Match Result = " +
                isMatch(s, p));
    }
}
