// Query on Segment Tree (Range Sum Query)

import java.util.*;

public class QueryOnSegmentTree {

    int[] tree;
    int n;

    // Constructor
    QueryOnSegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    // Build Segment Tree
    void build(int[] arr, int node, int start, int end) {

        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        build(arr, 2 * node + 1, start, mid);
        build(arr, 2 * node + 2, mid + 1, end);

        tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
    }

    // Range Sum Query
    int query(int node, int start, int end, int L, int R) {

        // No overlap
        if (R < start || end < L) {
            return 0;
        }

        // Complete overlap
        if (L <= start && end <= R) {
            return tree[node];
        }

        // Partial overlap
        int mid = (start + end) / 2;

        int leftSum = query(2 * node + 1, start, mid, L, R);
        int rightSum = query(2 * node + 2, mid + 1, end, L, R);

        return leftSum + rightSum;
    }

    // Main method
    public static void main(String[] args) {

        int[] arr = {1, 3, 5, 7, 9};

        QueryOnSegmentTree st = new QueryOnSegmentTree(arr);

        int L = 1, R = 3;

        System.out.println("Sum from index " + L + " to " + R + " = "
                + st.query(0, 0, st.n - 1, L, R));
    }
}
