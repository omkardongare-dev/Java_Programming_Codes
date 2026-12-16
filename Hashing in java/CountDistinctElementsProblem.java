// Count Distinct Elements Problem 
// Given an array, count the number of distinct (unique) elements.

import java.util.HashSet;

public class CountDistinctElementsProblem {

    public static void main(String[] args) {

        int[] arr = {4, 3, 2, 5, 6, 7, 3, 4, 2, 1};

        HashSet<Integer> set = new HashSet<>();

        // Add elements to HashSet
        for (int val : arr) {
            set.add(val);
        }

        // Number of distinct elements
        System.out.println("Distinct elements count: " + set.size());
    }
}
