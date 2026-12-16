//Largest Subarray With 0 Sum 
// Given an integer array, find the length of the largest subarray whose sum is 0.
// arr = {15, -2, 2, -8, 1, 7, 10, 23}
// Output = 5
// Subarray: {-2, 2, -8, 1, 7}

import java.util.HashMap;

public class LargestSubarrayWith0Sum {  // O(n)

    public static void main(String[] args) {

        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23};

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            // If sum becomes 0
            if (sum == 0) {
                maxLen = i + 1;
            }

            // If sum already exists
            if (map.containsKey(sum)) {
                maxLen = Math.max(maxLen, i - map.get(sum));
            } else {
                // Store first occurrence of sum
                map.put(sum, i);
            }
        }

        System.out.println("Largest subarray with 0 sum length: " + maxLen);
    }
}
