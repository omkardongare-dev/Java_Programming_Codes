// Counting Trees Problem
// find number of all possible BST's with given n nodes.
// n = 3(10, 20, 30)

public class CountingTreesProblem {

    public static long countBST(int n) {

        long[] dp = new long[n + 1];

        // Base cases
        dp[0] = 1; // empty tree
        dp[1] = 1; // single node

        // Fill DP table
        for (int nodes = 2; nodes <= n; nodes++) {
            dp[nodes] = 0;
            for (int root = 0; root < nodes; root++) {
                dp[nodes] += dp[root] * dp[nodes - root - 1];
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

        int n = 10; // nodes: 10, 20, 30

        System.out.println("Number of BSTs with " + n + " nodes = " + countBST(n));
    }
}
