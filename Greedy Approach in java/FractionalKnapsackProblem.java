// Fractional Knapsack
// given the weight and values of N items, put thes items in a knapsack of capacity W to get the maximum tatal values in the knapsack.
// value = [60,100,120]   weight = [10,20,30]    W = 50

import java.util.*;

public class FractionalKnapsackProblem {

    public static void main(String[] args) {
        int val[] = { 60, 100, 120 };
        int weight[] = { 10, 20, 30 };
        int W = 50;

        double ratio[][] = new double[val.length][2];
        // 0th col => idx; 1st col => ratio

        for (int i = 0; i < val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i] / (double) weight[i];
        }

        // Sort manually in descending order of ratio
        for (int i = 0; i < ratio.length - 1; i++) {
            for (int j = i + 1; j < ratio.length; j++) {
                if (ratio[i][1] < ratio[j][1]) {
                    double temp0 = ratio[i][0], temp1 = ratio[i][1];
                    ratio[i][0] = ratio[j][0];
                    ratio[i][1] = ratio[j][1];
                    ratio[j][0] = temp0;
                    ratio[j][1] = temp1;
                }
            }
        }
        int capacity = W;
        int finalval = 0;

        for (int i = ratio.length - 1; i >= 0; i--) {
            int idx = (int) ratio[i][0];
            if (capacity >= weight[idx]) { // include full item
                finalval += val[idx];
                capacity -= weight[idx];
            } else {
                // include fractional items
                finalval += (ratio[i][1] * capacity);
                capacity = 0;
                break;
            }
        }
        System.out.println("final value = " + finalval);
    }
}