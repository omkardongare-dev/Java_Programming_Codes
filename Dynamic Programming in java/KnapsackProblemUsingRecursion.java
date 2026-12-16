// 0/1 Knapsack Problem Using Recursion

/*
Recurrence Relation:
knapsack(i, W) = max(
    value[i] + knapsack(i-1, W - weight[i]),  // pick
    knapsack(i-1, W)                          // not pick
) 
*/

import java.util.*;

public class KnapsackProblemUsingRecursion {

    // Recursive function
    public static int knapsack(int[] value, int[] weight, int n, int W) {
        // Base case
        if (n == 0 || W == 0)
            return 0;

        // If current item weight is more than capacity, can't pick it
        if (weight[n - 1] > W)
            return knapsack(value, weight, n - 1, W);

        // Return max of pick or not pick
        int pick = value[n - 1] + knapsack(value, weight, n - 1, W - weight[n - 1]);
        int notPick = knapsack(value, weight, n - 1, W);

        return Math.max(pick, notPick);
    }

    public static void main(String[] args) {
        int value[] = {60, 100, 120};
        int weight[] = {10, 20, 30};
        int W = 50;
        int n = value.length;

        System.out.println(knapsack(value, weight, n, W));
    }
}
