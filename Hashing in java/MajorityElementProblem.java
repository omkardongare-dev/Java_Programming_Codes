// Majority Element Problem
// given an integer array of size n, find all element that apperars more than[n/3] times.
// nums[] = {1,3,2,5,1,3,5,1}
// nums[] = {1,2};

import java.util.HashMap;
import java.util.Set;

public class MajorityElementProblem {

    public static void main(String[] args) {

        // int[] nums = {1, 3, 2, 5, 1, 3, 5, 1};
        int[] nums = {1, 2};

        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                map.put(nums[i], map.get(nums[i]) + 1);
            } else {
                map.put(nums[i], 1);
            }
        }

        // Print majority elements (> n/3)
        Set<Integer> keySet = map.keySet();

        for (Integer key : keySet) {
            if (map.get(key) > n / 3) {
                System.out.println(key);
            }
        }
    }
}
