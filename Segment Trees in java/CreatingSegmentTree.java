// Creating Segment Tree

import java.util.*;

public class CreatingSegmentTree {

    int[] tree;
    int n;

    // Constructor
    CreatingSegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];   // segment tree size
        build(arr, 0, 0, n - 1);
    }

    // Build the segment tree
    void build(int[] arr, int node, int start, int end) {

        // Leaf node
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        // Build left and right subtrees
        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        // Internal node stores sum
        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Main method
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9};

        CreatingSegmentTree st = new CreatingSegmentTree(arr);

        // Root contains sum of entire array
        System.out.println("Segment Tree Root (Total Sum) = " + st.tree[0]);
    }
}
