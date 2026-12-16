// find if any pair in a sorted and rotated ArrayList has a target sum
// list = [11,15,6,8,9,10], target = 16.

import java.util.ArrayList;

public class PairInRotatedArrayList {

    public static boolean pairSum(ArrayList<Integer> list, int target) {

        int n = list.size();
        int bp = -1; // breaking point

        // find breaking point
        for (int i = 0; i < n - 1; i++) {
            if (list.get(i) > list.get(i + 1)) {
                bp = i;
                break;
            }
        }

        int left = (bp + 1) % n; // smallest element
        int right = bp;          // largest element

        while (left != right) {

            int sum = list.get(left) + list.get(right);

            if (sum == target) {
                return true;
            }

            if (sum < target) {
                left = (left + 1) % n;
            } else {
                right = (right - 1 + n) % n;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);

        int target = 16;

        System.out.println(pairSum(list, target));
    }
}
