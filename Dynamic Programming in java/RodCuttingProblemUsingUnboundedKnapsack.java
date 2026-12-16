// Rod Cutting Problem Using Unbounded Knapsack
// given a rod of length n inches and an array of prices that include prices of all pieces of size smaller than n.
// determine the maximun value obtainable by cutting up the rod and selling the price.
// length = 1 2 3 4 5 6 7 8
// price = 1 5 8 9 10 17 17 20
// rod length = 8

public class RodCuttingProblemUsingUnboundedKnapsack {

    public static int rodCutting(int[] price, int n) {

        // Length array: 1 to n
        int[] length = new int[n];
        for (int i = 0; i < n; i++) {
            length[i] = i + 1;
        }

        // DP table
        int[][] dp = new int[n + 1][n + 1];

        // Unbounded Knapsack logic
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                if (length[i - 1] <= j) {
                    dp[i][j] = Math.max(
                            dp[i - 1][j],                     // don't cut
                            price[i - 1] + dp[i][j - length[i - 1]] // cut (reuse allowed)
                    );
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][n];
    }

    public static void main(String[] args) {

        int[] price = {1, 5, 8, 9, 10, 17, 17, 20};
        int rodLength = 8;

        System.out.println("Maximum Obtainable Value = " +
                rodCutting(price, rodLength));
    }
}
