// Subarray Sum Equal to K 
// Given an integer array and an integer K, find the number of subarrays whose sum is equal to K.
// arr = {1, 1, 1}
// K = 2
// Output = 2
// Subarrays: {1,1} (index 0–1), {1,1} (index 1–2)

import java.util.HashMap;

public class SubarraySumEqualToK {   // O(n)

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};
        int k = 3;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Important: sum 0 occurs once
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : arr) {
            sum += num;

            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Number of subarrays with sum " + k + " = " + count);
    }
}
