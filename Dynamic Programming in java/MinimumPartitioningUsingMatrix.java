// Minimum Partitioning Using Matrix (DP)
// numbers[] = {1, 6, 11, 5}
// min diff = 1

public class MinimumPartitioningUsingMatrix {

    public static int minDifference(int[] nums) {

        int n = nums.length;
        int totalSum = 0;

        for (int num : nums)
            totalSum += num;

        int target = totalSum / 2;

        // DP matrix
        boolean[][] dp = new boolean[n + 1][target + 1];

        // Base case: sum 0 is always possible
        for (int i = 0; i <= n; i++)
            dp[i][0] = true;

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= target; j++) {

                if (nums[i - 1] <= j)
                    dp[i][j] = dp[i - 1][j] || dp[i - 1][j - nums[i - 1]];
                else
                    dp[i][j] = dp[i - 1][j];
            }
        }

        // Find the maximum j such that dp[n][j] is true
        int sum1 = 0;
        for (int j = target; j >= 0; j--) {
            if (dp[n][j]) {
                sum1 = j;
                break;
            }
        }

        int sum2 = totalSum - sum1;

        return Math.abs(sum2 - sum1);
    }

    public static void main(String[] args) {

        int[] numbers = {1, 6, 11, 5};

        System.out.println("Minimum Difference = " + minDifference(numbers));
    }
}
