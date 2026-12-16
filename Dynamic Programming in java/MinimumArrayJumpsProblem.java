// Minimum Array Jumps Problem
// int arr[] = 2,3,1,1,4
// min jumps = 2

import java.util.Arrays;

public class MinimumArrayJumpsProblem {

    public static int minJumps(int[] arr) {

        int n = arr.length;

        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);

        dp[0] = 0;

        // Build dp table
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (j + arr[j] >= i && dp[j] != Integer.MAX_VALUE) {
                    dp[i] = Math.min(dp[i], dp[j] + 1);
                }
            }
        }

        return dp[n - 1];
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 1, 4};

        System.out.println("Minimum Jumps = " + minJumps(arr));
    }
}
