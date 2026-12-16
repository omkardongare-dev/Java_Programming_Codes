// find the sum and min and max of sum in given subarrays 

import java.util.*;

public class SumofSubarrays {
    public static void printsubarrays(int numbers[]) {
        int ts = 0; // total subarrays
        int minSum = Integer.MAX_VALUE;
        int maxSum = Integer.MIN_VALUE;

        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                int sum = 0; // sum of current subarray

                // print subarray and calculate sum
                for (int k = start; k <= end; k++) {
                    System.out.print(numbers[k] + " ");
                    sum += numbers[k];
                }

                // update min and max sums
                if (sum < minSum) {
                    minSum = sum;
                }
                if (sum > maxSum) {
                    maxSum = sum;
                }

                ts++;
                System.out.println(" → Sum = " + sum);
            }
            System.out.println();
        }

        System.out.println("Total subarrays: " + ts);
        System.out.println("Minimum subarray sum: " + minSum);
        System.out.println("Maximum subarray sum: " + maxSum);
    }

    public static void main(String[] args) {
        int numbers[] = { 2, 4, 6, 8, 10, 12, 14, 16, 18, 20 };
        printsubarrays(numbers);
    }
}

