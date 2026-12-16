// Catalan Number Using Memoization

import java.util.Arrays;

public class CatalansNumberUsingMemoization {

    static int[] memo;

    public static int catalan(int n) {

        // Base case
        if (n <= 1)
            return 1;

        // Check if result is already computed
        if (memo[n] != -1)
            return memo[n];

        int result = 0;

        // Recursive formula with memoization
        for (int i = 0; i < n; i++) {
            result += catalan(i) * catalan(n - i - 1);
        }

        memo[n] = result; // store result
        return result;
    }

    public static void main(String[] args) {

        int n = 5;

        // Initialize memo array with -1
        memo = new int[n + 1];
        Arrays.fill(memo, -1);

        System.out.println("Catalan Number C(" + n + ") = " + catalan(n));
    }
}
