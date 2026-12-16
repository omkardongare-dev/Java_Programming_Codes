// Union and Intersection of Two Arrays
// Given two arrays, find:
// Union → all unique elements from both arrays
// Intersection → common elements in both arrays
// arr1 = {7, 3, 9}
// arr2 = {6, 3, 9, 2, 9, 4}
// Union = {7, 3, 9, 6, 2, 4}
// Intersection = {3, 9}

import java.util.HashSet;

public class UnionAndIntersectionOf2Arrays {   // O(n + m)

    public static void main(String[] args) {

        int[] arr1 = {7, 3, 9};
        int[] arr2 = {6, 3, 9, 2, 9, 4};

        HashSet<Integer> set = new HashSet<>();

        // -------- UNION --------
        for (int val : arr1) {
            set.add(val);
        }

        for (int val : arr2) {
            set.add(val);
        }

        System.out.println("Union:");
        for (int val : set) {
            System.out.print(val + " ");
        }

        // -------- INTERSECTION --------
        set.clear();

        for (int val : arr1) {
            set.add(val);
        }

        System.out.println("\nIntersection:");
        for (int val : arr2) {
            if (set.contains(val)) {
                System.out.print(val + " ");
                set.remove(val); // avoid duplicates
            }
        }
    }
}
