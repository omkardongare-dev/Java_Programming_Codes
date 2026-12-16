// Catalan Number Using Tabulation

public class CatalansNumberUsingTabulation {

    public static long catalan(int n) {

        long[] dp = new long[n + 1];

        // Base cases
        dp[0] = 1;
        dp[1] = 1;

        // Build table bottom-up
        for (int i = 2; i <= n; i++) {
            dp[i] = 0;
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println("Catalan Number C(" + n + ") = " + catalan(n));
    }
}
