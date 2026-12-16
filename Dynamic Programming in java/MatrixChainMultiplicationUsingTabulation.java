// Matrix Chain Multiplication (MCM)
// Using Tabulation (Bottom-Up DP)

public class MatrixChainMultiplicationUsingTabulation {

    public static int mcm(int[] arr) {

        int n = arr.length;
        int[][] dp = new int[n][n];

        // dp[i][i] = 0 (already default in Java)

        // chain length from 2 to n-1
        for (int len = 2; len < n; len++) {

            for (int i = 1; i <= n - len; i++) {

                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int cost = dp[i][k]
                             + dp[k + 1][j]
                             + arr[i - 1] * arr[k] * arr[j];

                    dp[i][j] = Math.min(dp[i][j], cost);
                }
            }
        }

        return dp[1][n - 1];
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 3};

        System.out.println("Minimum number of multiplications = " + mcm(arr));
    }
}
