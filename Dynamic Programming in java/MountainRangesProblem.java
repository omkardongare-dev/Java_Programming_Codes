// Mountain Ranges Problem
// gives up stroke and down stroke 
// at any moment the number of down strokes cannot be more than  number of up strokes.

public class MountainRangesProblem {

    public static long catalan(int n) {

        long[] dp = new long[n + 1];
        dp[0] = 1;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = 0;
            for (int j = 0; j < i; j++) {
                dp[i] += dp[j] * dp[i - j - 1];
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 3;

        System.out.println("Number of Mountain Ranges = " + catalan(n));
    }
}
