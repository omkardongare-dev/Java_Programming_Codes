// find number of ways to reach from (0,0) to (N-1, M-1) in a NxM grid.
// Allowed moves - right to down.

import java.util.*;

public class WaysToReachGridProblem {

    public static int countWays(int i, int j, int n, int m) {

        // base case: reached destination
        if (i == n - 1 && j == m - 1) {   // condn for last cell
            return 1;
        }

        // out of boundary
        if (i >= n || j >= m) {  // boundary cross condn
            return 0;
        }

        // move right + move down
        int rightWays = countWays(i, j + 1, n, m);
        int downWays = countWays(i + 1, j, n, m);

        return rightWays + downWays;
    }

    public static void main(String[] args) {
        int n = 5, m = 5;
        System.out.println("Number of ways = " + countWays(0, 0, n, m));
    }
}