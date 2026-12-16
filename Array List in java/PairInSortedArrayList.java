// find if any pair in a sorted ArrayList has a target sum.
// list = [1,2,3,4,5,6], target = 5.
// using 2 pointer approach

import java.util.ArrayList;

public class PairInSortedArrayList {

    public static boolean pairSum(ArrayList<Integer> list, int target) {

        int left = 0;
        int right = list.size() - 1;

        while (left < right) {

            int sum = list.get(left) + list.get(right);

            if (sum == target) {
                return true;   // pair found
            }

            if (sum < target) {
                left++;        // move left pointer
            } else {
                right--;       // move right pointer
            }
        }

        return false;           // no pair found
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);
        list.add(6);

        int target = 5;

        System.out.println(pairSum(list, target));
    }
}