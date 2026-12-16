// Segment Tree in java

import java.util.*;

public class SegmentTree {

    int[] tree;
    int n;

    // Constructor
    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build segment tree
    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);
            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    // 🔹 MAIN METHOD (REQUIRED)
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9};

        SegmentTree st = new SegmentTree(arr);

        // Print root of segment tree (sum of array)
        System.out.println("Total Sum = " + st.tree[0]);
    }
}
