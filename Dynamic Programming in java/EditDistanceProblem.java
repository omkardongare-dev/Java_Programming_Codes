// Edit Distance Problem
// given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2.
// you have a following therr operations permitted on a word:
// - insert a character
// - delete a character
// - replace a character

public class EditDistanceProblem {

    public static int editDistance(String word1, String word2) {

        int m = word1.length();
        int n = word2.length();

        int[][] dp = new int[m + 1][n + 1];

        // Base cases
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i; // delete all characters
        }
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j; // insert all characters
        }

        // Fill DP table
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(
                            Math.min(dp[i - 1][j], dp[i][j - 1]),
                            dp[i - 1][j - 1]
                    );
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {

        String word1 = "horse";
        String word2 = "ros";

        System.out.println("Minimum Edit Distance = " +
                editDistance(word1, word2));
    }
}
