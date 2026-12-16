// Coin Change Problem Using 0/1 Knapsack

public class CoinChangeProblemUsing01Knapsack {

    public static int coinChangeWays(int[] coins, int amount) {

        int n = coins.length;

        int[][] dp = new int[n + 1][amount + 1];

        // Base case: 1 way to make sum 0 (select no coins)
        for (int i = 0; i <= n; i++) {
            dp[i][0] = 1;
        }

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= amount; j++) {

                if (coins[i - 1] <= j) {
                    dp[i][j] = dp[i - 1][j] 
                             + dp[i - 1][j - coins[i - 1]];
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        return dp[n][amount];
    }

    public static void main(String[] args) {

        int[] coins = {1, 2, 3};
        int amount = 4;

        System.out.println("Number of ways = " +
                coinChangeWays(coins, amount));
    }
}
