// Climbing Stars Problem Using Recursion
// count was to reach the nth stair. the person can climb either 1 stair or 2 stair at a time.

import java.util.*;

public class ClimbingStairsProblemUsingRecursion {

    public static int countWays(int n) {
        // Base cases
        if (n == 0)
            return 1;
        if (n < 0)
            return 0;

        // Recursive calls
        return countWays(n - 1) + countWays(n - 2);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(countWays(n));
    }
}
